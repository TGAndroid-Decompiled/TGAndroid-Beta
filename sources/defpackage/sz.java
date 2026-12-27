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
public final class sz implements c07 {
    public final MediaCodec a;
    public final vz b;
    public final e07 c;
    public final lv6 d;
    public boolean e;
    public byte f = 0;

    public sz(MediaCodec mediaCodec, HandlerThread handlerThread, e07 e07Var, lv6 lv6Var) {
        this.a = mediaCodec;
        this.b = new vz(handlerThread);
        this.c = e07Var;
        this.d = lv6Var;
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
        lv6 lv6Var;
        vz vzVar = this.b;
        HandlerThread handlerThread = vzVar.b;
        if (vzVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(vzVar, handler);
        vzVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (lv6Var = this.d) != null) {
            lv6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void c(int i, z83 z83Var, long j, int i2) {
        this.c.c(i, z83Var, j, i2);
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.l++;
            Handler handler = vzVar.c;
            String str = ghe.a;
            handler.post(new b1(vzVar, (byte) 29));
        }
        this.a.start();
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
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            mediaFormat = vzVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final void h(int i, int i2, int i3, long j) {
        this.c.h(i, i2, i3, j);
    }

    @Override
    public final void i(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void j() {
        this.a.detachOutputSurface();
    }

    @Override
    public final void k(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int l() {
        boolean z;
        this.c.e1();
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.b();
            boolean z2 = false;
            if (vzVar.l <= 0 && !vzVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            pp ppVar = vzVar.d;
            int i2 = ppVar.c;
            int i3 = ppVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = ppVar.b[i2];
                    ppVar.c = (i2 + 1) & ppVar.e;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            return i;
        }
    }

    @Override
    public final int m(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.e1();
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.b();
            boolean z2 = false;
            if (vzVar.l <= 0 && !vzVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            pp ppVar = vzVar.e;
            int i = ppVar.c;
            int i2 = ppVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = ppVar.b[i];
                ppVar.c = (i + 1) & ppVar.e;
                if (i3 >= 0) {
                    vzVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) vzVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    vzVar.h = (MediaFormat) vzVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final boolean n(hk3 hk3Var) {
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.o = hk3Var;
        }
        return true;
    }

    @Override
    public final void o(fvd fvdVar) {
        vz vzVar = this.b;
        synchronized (vzVar.a) {
            vzVar.b();
            this.c.e1();
            fvdVar.run();
        }
    }

    @Override
    public final void p(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void q(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void r(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz.release():void");
    }

    @Override
    public final void s(t07 t07Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new pz(this, t07Var, (byte) 0), handler);
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }

    @Override
    public final void t(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
