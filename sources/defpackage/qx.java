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
public final class qx implements pp6 {
    public final MediaCodec a;
    public final tx b;
    public final rp6 c;
    public final ml6 d;
    public boolean e;
    public byte f = 0;

    public qx(MediaCodec mediaCodec, HandlerThread handlerThread, rp6 rp6Var, ml6 ml6Var) {
        this.a = mediaCodec;
        this.b = new tx(handlerThread);
        this.c = rp6Var;
        this.d = ml6Var;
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
    public final void a(int i, m53 m53Var, long j, int i2) {
        this.c.a(i, m53Var, j, i2);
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
        this.c.e();
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.b();
            boolean z2 = false;
            if (txVar.l <= 0 && !txVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            on onVar = txVar.d;
            int i2 = onVar.c;
            int i3 = onVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = onVar.b[i2];
                    onVar.c = (i2 + 1) & onVar.e;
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
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.l++;
            Handler handler = txVar.c;
            String str = jhc.a;
            handler.post(new c1(txVar, (byte) 26));
        }
        this.a.start();
    }

    @Override
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.e();
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.b();
            boolean z2 = false;
            if (txVar.l <= 0 && !txVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            on onVar = txVar.e;
            int i = onVar.c;
            int i2 = onVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = onVar.b[i];
                onVar.c = (i + 1) & onVar.e;
                if (i3 >= 0) {
                    txVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) txVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    txVar.h = (MediaFormat) txVar.g.remove();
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
        tx txVar = this.b;
        synchronized (txVar.a) {
            mediaFormat = txVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final void h(lwb lwbVar) {
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.b();
            this.c.e();
            lwbVar.run();
        }
    }

    @Override
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final boolean j(fo3 fo3Var) {
        tx txVar = this.b;
        synchronized (txVar.a) {
            txVar.o = fo3Var;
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
    public final void m(gq6 gq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new nx(this, gq6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        ml6 ml6Var;
        tx txVar = this.b;
        HandlerThread handlerThread = txVar.b;
        if (txVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(txVar, handler);
        txVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (ml6Var = this.d) != null) {
            ml6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
