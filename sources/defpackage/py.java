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
public final class py implements fs6 {
    public final MediaCodec a;
    public final sy b;
    public final hs6 c;
    public final co6 d;
    public boolean e;
    public byte f = 0;

    public py(MediaCodec mediaCodec, HandlerThread handlerThread, hs6 hs6Var, co6 co6Var) {
        this.a = mediaCodec;
        this.b = new sy(handlerThread);
        this.c = hs6Var;
        this.d = co6Var;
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
    public final void a(int i, p63 p63Var, long j, int i2) {
        this.c.a(i, p63Var, j, i2);
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override
    public final boolean c(cv4 cv4Var) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.o = cv4Var;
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
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.l++;
            Handler handler = syVar.c;
            String str = wkc.a;
            handler.post(new c1(syVar, (byte) 28));
        }
        this.a.start();
    }

    @Override
    public final int g() {
        boolean z;
        this.c.d();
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
            po poVar = syVar.d;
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
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.d();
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
            po poVar = syVar.e;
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
    public final void i(xzb xzbVar) {
        sy syVar = this.b;
        synchronized (syVar.a) {
            syVar.b();
            this.c.d();
            xzbVar.run();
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
    public final void m(ws6 ws6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, ws6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        co6 co6Var;
        sy syVar = this.b;
        HandlerThread handlerThread = syVar.b;
        if (syVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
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
        if (Build.VERSION.SDK_INT >= 35 && (co6Var = this.d) != null) {
            co6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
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
