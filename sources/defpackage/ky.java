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
public final class ky implements ar6 {
    public final MediaCodec a;
    public final ny b;
    public final cr6 c;
    public final wm6 d;
    public boolean e;
    public byte f = 0;

    public ky(MediaCodec mediaCodec, HandlerThread handlerThread, cr6 cr6Var, wm6 wm6Var) {
        this.a = mediaCodec;
        this.b = new ny(handlerThread);
        this.c = cr6Var;
        this.d = wm6Var;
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
    public final void a(int i, j63 j63Var, long j, int i2) {
        this.c.a(i, j63Var, j, i2);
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
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.b();
            boolean z2 = false;
            if (nyVar.l <= 0 && !nyVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            io ioVar = nyVar.d;
            int i2 = ioVar.c;
            int i3 = ioVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = ioVar.b[i2];
                    ioVar.c = (i2 + 1) & ioVar.e;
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
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.l++;
            Handler handler = nyVar.c;
            String str = dkc.a;
            handler.post(new c1(nyVar, (byte) 26));
        }
        this.a.start();
    }

    @Override
    public final boolean g(pm4 pm4Var) {
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.o = pm4Var;
        }
        return true;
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
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            mediaFormat = nyVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.c();
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.b();
            boolean z2 = false;
            if (nyVar.l <= 0 && !nyVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            io ioVar = nyVar.e;
            int i = ioVar.c;
            int i2 = ioVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = ioVar.b[i];
                ioVar.c = (i + 1) & ioVar.e;
                if (i3 >= 0) {
                    nyVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) nyVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    nyVar.h = (MediaFormat) nyVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void i(dzb dzbVar) {
        ny nyVar = this.b;
        synchronized (nyVar.a) {
            nyVar.b();
            this.c.c();
            dzbVar.run();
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
    public final void m(rr6 rr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new hy(this, rr6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        wm6 wm6Var;
        ny nyVar = this.b;
        HandlerThread handlerThread = nyVar.b;
        if (nyVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(nyVar, handler);
        nyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (wm6Var = this.d) != null) {
            wm6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
