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
public final class uy implements zy6 {
    public final MediaCodec a;
    public final xy b;
    public final bz6 c;
    public final iu6 d;
    public boolean e;
    public byte f = 0;

    public uy(MediaCodec mediaCodec, HandlerThread handlerThread, bz6 bz6Var, iu6 iu6Var) {
        this.a = mediaCodec;
        this.b = new xy(handlerThread);
        this.c = bz6Var;
        this.d = iu6Var;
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
        iu6 iu6Var;
        xy xyVar = this.b;
        HandlerThread handlerThread = xyVar.b;
        if (xyVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(xyVar, handler);
        xyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (iu6Var = this.d) != null) {
            iu6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void c(int i, e83 e83Var, long j, int i2) {
        this.c.c(i, e83Var, j, i2);
    }

    @Override
    public final void f(int i, int i2, int i3, long j) {
        this.c.f(i, i2, i3, j);
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        xy xyVar = this.b;
        synchronized (xyVar.a) {
            xyVar.l++;
            Handler handler = xyVar.c;
            String str = ovc.a;
            handler.post(new b1(xyVar, (byte) 27));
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
        xy xyVar = this.b;
        synchronized (xyVar.a) {
            mediaFormat = xyVar.h;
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
    public final boolean i(kn4 kn4Var) {
        xy xyVar = this.b;
        synchronized (xyVar.a) {
            xyVar.o = kn4Var;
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
        this.c.s0();
        xy xyVar = this.b;
        synchronized (xyVar.a) {
            xyVar.b();
            boolean z2 = false;
            if (xyVar.l <= 0 && !xyVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            ro roVar = xyVar.d;
            int i2 = roVar.c;
            int i3 = roVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = roVar.b[i2];
                    roVar.c = (i2 + 1) & roVar.e;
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
        this.c.s0();
        xy xyVar = this.b;
        synchronized (xyVar.a) {
            xyVar.b();
            boolean z2 = false;
            if (xyVar.l <= 0 && !xyVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            ro roVar = xyVar.e;
            int i = roVar.c;
            int i2 = roVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = roVar.b[i];
                roVar.c = (i + 1) & roVar.e;
                if (i3 >= 0) {
                    xyVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) xyVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    xyVar.h = (MediaFormat) xyVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void m(z9c z9cVar) {
        xy xyVar = this.b;
        synchronized (xyVar.a) {
            xyVar.b();
            this.c.s0();
            z9cVar.run();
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
    public final void q(qz6 qz6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ry(this, qz6Var, (byte) 0), handler);
    }

    @Override
    public final void r(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
