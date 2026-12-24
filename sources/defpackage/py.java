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
public final class py implements gu6 {
    public final MediaCodec a;
    public final sy b;
    public final iu6 c;
    public final qp6 d;
    public boolean e;
    public byte f = 0;

    public py(MediaCodec mediaCodec, HandlerThread handlerThread, iu6 iu6Var, qp6 qp6Var) {
        this.a = mediaCodec;
        this.b = new sy(handlerThread);
        this.c = iu6Var;
        this.d = qp6Var;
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
        qp6 qp6Var;
        sy syVar = this.b;
        HandlerThread handlerThread = syVar.b;
        if (syVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        uaf.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(syVar, handler);
        syVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (qp6Var = this.d) != null) {
            qp6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void e(int i, w63 w63Var, long j, int i2) {
        this.c.e(i, w63Var, j, i2);
    }

    @Override
    public final void f(int i, int i2, int i3, long j) {
        this.c.f(i, i2, i3, j);
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.l++;
            Handler handler = syVar.c;
            String str = spc.a;
            handler.post(new c1(syVar, (byte) 27));
        }
        this.a.start();
    }

    @Override
    public final void g(int i) {
        this.a.releaseOutputBuffer(i, false);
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
        sy syVar = this.b;
        synchronized (syVar.a) {
            mediaFormat = syVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final void h() {
        this.a.detachOutputSurface();
    }

    @Override
    public final boolean i(zd3 zd3Var) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.o = zd3Var;
        }
        return true;
    }

    @Override
    public final void j(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int k() {
        boolean z;
        this.c.u1();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            boolean z2 = false;
            if (syVar.l <= 0 && !syVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            qo qoVar = syVar.d;
            int i2 = qoVar.c;
            int i3 = qoVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = qoVar.b[i2];
                    qoVar.c = (i2 + 1) & qoVar.e;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            return i;
        }
    }

    @Override
    public final int l(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.u1();
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            boolean z2 = false;
            if (syVar.l <= 0 && !syVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            qo qoVar = syVar.e;
            int i = qoVar.c;
            int i2 = qoVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = qoVar.b[i];
                qoVar.c = (i + 1) & qoVar.e;
                if (i3 >= 0) {
                    syVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) syVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    syVar.h = (MediaFormat) syVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void m(e4c e4cVar) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            this.c.u1();
            e4cVar.run();
        }
    }

    @Override
    public final void n(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void o(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void p(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void q(wu6 wu6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, wu6Var, (byte) 0), handler);
    }

    @Override
    public final void r(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
