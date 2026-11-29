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
public final class sy implements ho6 {
    public final MediaCodec a;
    public final vy b;
    public final jo6 c;
    public final fk6 d;
    public boolean e;
    public byte f = 0;

    public sy(MediaCodec mediaCodec, HandlerThread handlerThread, jo6 jo6Var, fk6 fk6Var) {
        this.a = mediaCodec;
        this.b = new vy(handlerThread);
        this.c = jo6Var;
        this.d = fk6Var;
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
    public final void a(int i, n53 n53Var, long j, int i2) {
        this.c.a(i, n53Var, j, i2);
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
        vy vyVar = this.b;
        synchronized (vyVar.a) {
            vyVar.b();
            boolean z2 = false;
            if (vyVar.l <= 0 && !vyVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            qo qoVar = vyVar.d;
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
    public final void flush() {
        this.c.flush();
        this.a.flush();
        vy vyVar = this.b;
        synchronized (vyVar.a) {
            vyVar.l++;
            Handler handler = vyVar.c;
            String str = ifc.a;
            handler.post(new c1(vyVar, (byte) 28));
        }
        this.a.start();
    }

    @Override
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.c();
        vy vyVar = this.b;
        synchronized (vyVar.a) {
            vyVar.b();
            boolean z2 = false;
            if (vyVar.l <= 0 && !vyVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            qo qoVar = vyVar.e;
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
                    vyVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) vyVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    vyVar.h = (MediaFormat) vyVar.g.remove();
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
        vy vyVar = this.b;
        synchronized (vyVar.a) {
            mediaFormat = vyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final boolean h(a54 a54Var) {
        vy vyVar = this.b;
        synchronized (vyVar.a) {
            vyVar.o = a54Var;
        }
        return true;
    }

    @Override
    public final void i(lub lubVar) {
        vy vyVar = this.b;
        synchronized (vyVar.a) {
            vyVar.b();
            this.c.c();
            lubVar.run();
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
    public final void m(zo6 zo6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new py(this, zo6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        fk6 fk6Var;
        vy vyVar = this.b;
        HandlerThread handlerThread = vyVar.b;
        if (vyVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(vyVar, handler);
        vyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (fk6Var = this.d) != null) {
            fk6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sy.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
