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
public final class oy implements es6 {
    public final MediaCodec a;
    public final ry b;
    public final gs6 c;
    public final bo6 d;
    public boolean e;
    public byte f = 0;

    public oy(MediaCodec mediaCodec, HandlerThread handlerThread, gs6 gs6Var, bo6 bo6Var) {
        this.a = mediaCodec;
        this.b = new ry(handlerThread);
        this.c = gs6Var;
        this.d = bo6Var;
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
    public final void a(int i, n63 n63Var, long j, int i2) {
        this.c.a(i, n63Var, j, i2);
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override
    public final boolean c(av4 av4Var) {
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.o = av4Var;
        }
        return true;
    }

    @Override
    public final void d(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.l++;
            Handler handler = ryVar.c;
            String str = nkc.a;
            handler.post(new c1(ryVar, (byte) 27));
        }
        this.a.start();
    }

    @Override
    public final int g() {
        boolean z;
        this.c.d();
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.b();
            boolean z2 = false;
            if (ryVar.l <= 0 && !ryVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            po poVar = ryVar.d;
            int i2 = poVar.c;
            int i3 = poVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = poVar.b[i2];
                    poVar.c = (i2 + 1) & poVar.e;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            return i;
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
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            mediaFormat = ryVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.d();
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.b();
            boolean z2 = false;
            if (ryVar.l <= 0 && !ryVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            po poVar = ryVar.e;
            int i = poVar.c;
            int i2 = poVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = poVar.b[i];
                poVar.c = (i + 1) & poVar.e;
                if (i3 >= 0) {
                    ryVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) ryVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    ryVar.h = (MediaFormat) ryVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void i(szb szbVar) {
        ry ryVar = this.b;
        synchronized (ryVar.a) {
            ryVar.b();
            this.c.d();
            szbVar.run();
        }
    }

    @Override
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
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
    public final void m(vs6 vs6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ly(this, vs6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        bo6 bo6Var;
        ry ryVar = this.b;
        HandlerThread handlerThread = ryVar.b;
        if (ryVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(ryVar, handler);
        ryVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (bo6Var = this.d) != null) {
            bo6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
