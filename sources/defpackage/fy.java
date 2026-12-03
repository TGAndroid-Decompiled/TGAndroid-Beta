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
public final class fy implements jq6 {
    public final MediaCodec a;
    public final iy b;
    public final lq6 c;
    public final hm6 d;
    public boolean e;
    public byte f = 0;

    public fy(MediaCodec mediaCodec, HandlerThread handlerThread, lq6 lq6Var, hm6 hm6Var) {
        this.a = mediaCodec;
        this.b = new iy(handlerThread);
        this.c = lq6Var;
        this.d = hm6Var;
    }

    public static String o(int i, String str) {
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

    @Override
    public final void a(int i, g63 g63Var, long j, int i2) {
        this.c.a(i, g63Var, j, i2);
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int f() {
        boolean z;
        this.c.c();
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.b();
            boolean z2 = false;
            if (iyVar.l <= 0 && !iyVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            co coVar = iyVar.d;
            int i2 = coVar.c;
            int i3 = coVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = coVar.b[i2];
                    coVar.c = (i2 + 1) & coVar.e;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            return i;
        }
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.l++;
            Handler handler = iyVar.c;
            String str = hic.a;
            handler.post(new c1(iyVar, (byte) 26));
        }
        this.a.start();
    }

    @Override
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.c();
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.b();
            boolean z2 = false;
            if (iyVar.l <= 0 && !iyVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            co coVar = iyVar.e;
            int i = coVar.c;
            int i2 = coVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = coVar.b[i];
                coVar.c = (i + 1) & coVar.e;
                if (i3 >= 0) {
                    iyVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) iyVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    iyVar.h = (MediaFormat) iyVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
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
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            mediaFormat = iyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final void h(fxb fxbVar) {
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.b();
            this.c.c();
            fxbVar.run();
        }
    }

    @Override
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final boolean j(ap3 ap3Var) {
        iy iyVar = this.b;
        synchronized (iyVar.a) {
            iyVar.o = ap3Var;
        }
        return true;
    }

    @Override
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void m(ar6 ar6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new cy(this, ar6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        hm6 hm6Var;
        iy iyVar = this.b;
        HandlerThread handlerThread = iyVar.b;
        if (iyVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(iyVar, handler);
        iyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.d) != null) {
            hm6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
