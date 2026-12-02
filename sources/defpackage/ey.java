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
public final class ey implements iq6 {
    public final MediaCodec a;
    public final hy b;
    public final kq6 c;
    public final gm6 d;
    public boolean e;
    public byte f = 0;

    public ey(MediaCodec mediaCodec, HandlerThread handlerThread, kq6 kq6Var, gm6 gm6Var) {
        this.a = mediaCodec;
        this.b = new hy(handlerThread);
        this.c = kq6Var;
        this.d = gm6Var;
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
    public final void a(int i, f63 f63Var, long j, int i2) {
        this.c.a(i, f63Var, j, i2);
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
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.b();
            boolean z2 = false;
            if (hyVar.l <= 0 && !hyVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            bo boVar = hyVar.d;
            int i2 = boVar.c;
            int i3 = boVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = boVar.b[i2];
                    boVar.c = (i2 + 1) & boVar.e;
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
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.l++;
            Handler handler = hyVar.c;
            String str = hic.a;
            handler.post(new c1(hyVar, (byte) 26));
        }
        this.a.start();
    }

    @Override
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.c();
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.b();
            boolean z2 = false;
            if (hyVar.l <= 0 && !hyVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            bo boVar = hyVar.e;
            int i = boVar.c;
            int i2 = boVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = boVar.b[i];
                boVar.c = (i + 1) & boVar.e;
                if (i3 >= 0) {
                    hyVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) hyVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    hyVar.h = (MediaFormat) hyVar.g.remove();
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
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            mediaFormat = hyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final void h(gxb gxbVar) {
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.b();
            this.c.c();
            gxbVar.run();
        }
    }

    @Override
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final boolean j(zo3 zo3Var) {
        hy hyVar = this.b;
        synchronized (hyVar.a) {
            hyVar.o = zo3Var;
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
    public final void m(zq6 zq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ay(this, zq6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        gm6 gm6Var;
        hy hyVar = this.b;
        HandlerThread handlerThread = hyVar.b;
        if (hyVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(hyVar, handler);
        hyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (gm6Var = this.d) != null) {
            gm6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
