package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class dz implements et6 {
    public final MediaCodec a;
    public final gz b;
    public final gt6 c;
    public final dp6 d;
    public boolean e;
    public byte f = 0;

    public dz(MediaCodec mediaCodec, HandlerThread handlerThread, gt6 gt6Var, dp6 dp6Var) {
        this.a = mediaCodec;
        this.b = new gz(handlerThread);
        this.c = gt6Var;
        this.d = dp6Var;
    }

    public static String a(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public final void b(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        dp6 dp6Var;
        gz gzVar = this.b;
        HandlerThread handlerThread = gzVar.b;
        if (gzVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(gzVar, handler);
        gzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (dp6Var = this.d) != null) {
            dp6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void d(int i, d63 d63Var, long j, int i2) {
        this.c.d(i, d63Var, j, i2);
    }

    @Override
    public final void e(int i, int i2, int i3, long j) {
        this.c.e(i, i2, i3, j);
    }

    @Override
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.l++;
            Handler handler = gzVar.c;
            String str = t7f.a;
            handler.post(new b1(gzVar, (byte) 29));
        }
        this.a.start();
    }

    @Override
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            mediaFormat = gzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final boolean h(ae3 ae3Var) {
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.o = ae3Var;
        }
        return true;
    }

    @Override
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int j() {
        boolean z;
        this.c.B0();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            boolean z2 = false;
            if (gzVar.l <= 0 && !gzVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            cp cpVar = gzVar.d;
            int i2 = cpVar.c;
            int i3 = cpVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = cpVar.b[i2];
                    cpVar.c = (i2 + 1) & cpVar.e;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            return i;
        }
    }

    @Override
    public final int k(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.B0();
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            boolean z2 = false;
            if (gzVar.l <= 0 && !gzVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            cp cpVar = gzVar.e;
            int i = cpVar.c;
            int i2 = cpVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = cpVar.b[i];
                cpVar.c = (i + 1) & cpVar.e;
                if (i3 >= 0) {
                    gzVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) gzVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    gzVar.h = (MediaFormat) gzVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void l(kme kmeVar) {
        gz gzVar = this.b;
        synchronized (gzVar.a) {
            gzVar.b();
            this.c.B0();
            kmeVar.run();
        }
    }

    @Override
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void p(vt6 vt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new az(this, vt6Var, (byte) 0), handler);
    }

    @Override
    public final void q(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
