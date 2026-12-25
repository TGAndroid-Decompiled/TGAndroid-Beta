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
public final class uz implements vz6 {
    public final MediaCodec a;
    public final xz b;
    public final xz6 c;
    public final pv6 d;
    public boolean e;
    public byte f = 0;

    public uz(MediaCodec mediaCodec, HandlerThread handlerThread, xz6 xz6Var, pv6 pv6Var) {
        this.a = mediaCodec;
        this.b = new xz(handlerThread);
        this.c = xz6Var;
        this.d = pv6Var;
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
        pv6 pv6Var;
        xz xzVar = this.b;
        HandlerThread handlerThread = xzVar.b;
        if (xzVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(xzVar, handler);
        xzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (pv6Var = this.d) != null) {
            pv6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void c(int i, g93 g93Var, long j, int i2) {
        this.c.c(i, g93Var, j, i2);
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
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.l++;
            Handler handler = xzVar.c;
            String str = swc.a;
            handler.post(new b1(xzVar, (byte) 29));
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
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            mediaFormat = xzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final boolean h(mo4 mo4Var) {
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.o = mo4Var;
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
        this.c.h1();
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.b();
            boolean z2 = false;
            if (xzVar.l <= 0 && !xzVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            rp rpVar = xzVar.d;
            int i2 = rpVar.c;
            int i3 = rpVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = rpVar.b[i2];
                    rpVar.c = (i2 + 1) & rpVar.e;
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
        this.c.h1();
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.b();
            boolean z2 = false;
            if (xzVar.l <= 0 && !xzVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            rp rpVar = xzVar.e;
            int i = rpVar.c;
            int i2 = rpVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = rpVar.b[i];
                rpVar.c = (i + 1) & rpVar.e;
                if (i3 >= 0) {
                    xzVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) xzVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    xzVar.h = (MediaFormat) xzVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void l(tac tacVar) {
        xz xzVar = this.b;
        synchronized (xzVar.a) {
            xzVar.b();
            this.c.h1();
            tacVar.run();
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
    public final void p(m07 m07Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new rz(this, m07Var, (byte) 0), handler);
    }

    @Override
    public final void q(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
