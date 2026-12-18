package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class oe4 extends pu2 {
    public static final int[] Q = {2, 3, 6, 7, 8, 9, 11, 14};
    public static final int[] R = {1920, 1088};
    public static final short S;
    public int H;
    public boolean I;
    public kz4 J;
    public kz4 K;
    public boolean L;
    public ScheduledFuture M;
    public CountDownLatch N;
    public volatile boolean O;
    public volatile RuntimeException P;
    public final e85 d;
    public lh3 e;
    public final int f;
    public final Surface h;
    public final SurfaceTexture n;
    public final float[] r;
    public final ConcurrentLinkedQueue s;
    public final ScheduledExecutorService w;
    public final boolean x;
    public int y;

    static {
        long j;
        if (ovc.S()) {
            j = 20000;
        } else {
            j = 500;
        }
        S = (int) j;
    }

    public oe4(e85 e85Var, final pyc pycVar, boolean z, boolean z2) {
        super(pycVar);
        this.d = e85Var;
        this.L = z;
        this.x = z2;
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            c0e.d();
            int i = iArr[0];
            c0e.b(36197, i, 9729);
            this.f = i;
            SurfaceTexture surfaceTexture = new SurfaceTexture(i);
            this.n = surfaceTexture;
            this.r = new float[16];
            this.s = new ConcurrentLinkedQueue();
            this.w = Executors.newSingleThreadScheduledExecutor(new hv2("ExtTexMgr:Timer", (byte) 2));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() {
                @Override
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    pycVar.f(new me4(oe4.this, (byte) 3), false);
                }
            });
            this.h = new Surface(surfaceTexture);
        } catch (n85 e) {
            throw new kyc(e);
        }
    }

    public static float u(float f, int i) {
        int i2 = i;
        for (int i3 = 2; i3 <= 256; i3 <<= 1) {
            int i4 = (((i + i3) - 1) / i3) * i3;
            if (y(f, i4, i) < y(f, i2, i)) {
                i2 = i4;
            }
        }
        for (int i5 = 0; i5 < 2; i5++) {
            int i6 = R[i5];
            if (i6 >= i && y(f, i6, i) < y(f, i2, i)) {
                i2 = i6;
            }
        }
        if (y(f, i2, i) > 1.0E-9f) {
            return f;
        }
        return i / i2;
    }

    public static float y(float f, int i, int i2) {
        float f2 = 1.0f;
        for (int i3 = 0; i3 <= 2; i3++) {
            float f3 = ((i2 - i3) / i) - f;
            if (Math.abs(f3) < f2) {
                f2 = Math.abs(f3);
            }
        }
        return f2;
    }

    @Override
    public final void G() {
        ((pyc) this.a).f(new mg1(this, this.e, (byte) 2), true);
    }

    @Override
    public final void d() {
        this.O = true;
    }

    @Override
    public final void e() {
        this.y = 0;
        this.J = null;
        this.s.clear();
        this.K = null;
        super.e();
    }

    @Override
    public final Surface f() {
        return this.h;
    }

    @Override
    public final int g() {
        return this.s.size();
    }

    @Override
    public final void g0(l85 l85Var) {
        ((pyc) this.a).f(new me4(this, (byte) 4), true);
    }

    @Override
    public final void k(kz4 kz4Var) {
        this.K = kz4Var;
        if (!this.L) {
            this.s.add(kz4Var);
        }
        ((pyc) this.a).f(new me4(this, (byte) 0), true);
    }

    @Override
    public final void l() {
        this.n.release();
        this.h.release();
        this.w.shutdownNow();
    }

    @Override
    public final void m() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.N = countDownLatch;
        ((pyc) this.a).f(new me4(this, (byte) 2), true);
        try {
            if (!countDownLatch.await(S, TimeUnit.MILLISECONDS)) {
                v0e.g("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            v0e.g("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.N = null;
        if (this.P == null) {
            return;
        }
        throw this.P;
    }

    @Override
    public final void n(kz4 kz4Var, boolean z) {
        this.L = z;
        if (z) {
            this.K = kz4Var;
            ew4 ew4Var = kz4Var.a;
            this.n.setDefaultBufferSize(ew4Var.A, ew4Var.B);
        }
    }

    @Override
    public final void q(lh3 lh3Var) {
        this.y = 0;
        this.e = lh3Var;
    }

    @Override
    public final void s() {
        ((pyc) this.a).f(new me4(this, (byte) 1), true);
    }

    public final void w() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.y != 0 && this.H != 0 && this.J == null) {
            this.n.updateTexImage();
            int i7 = 1;
            this.H--;
            kz4 kz4Var = (kz4) this.s.element();
            this.J = kz4Var;
            this.y--;
            this.n.getTransformMatrix(this.r);
            long timestamp = (this.n.getTimestamp() / 1000) + kz4Var.b;
            if (this.x) {
                float[] fArr = this.r;
                ew4 ew4Var = kz4Var.a;
                int i8 = ew4Var.A;
                int i9 = ew4Var.B;
                int i10 = 0;
                if (fArr.length != 16) {
                    i = 1;
                } else {
                    i = 0;
                }
                int[] iArr = Q;
                for (int i11 = 0; i11 < 8; i11++) {
                    if (Math.abs(fArr[iArr[i11]]) > 1.0E-9f) {
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    i |= i6;
                }
                if (Math.abs(fArr[10] - 1.0f) > 1.0E-9f) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                int i12 = i | i2;
                if (Math.abs(fArr[15] - 1.0f) > 1.0E-9f) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                int i13 = i12 | i3;
                char c = '\r';
                char c2 = '\f';
                char c3 = 4;
                if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
                    if (Math.abs(fArr[1]) > 1.0E-9f) {
                        i5 = 1;
                    } else {
                        i5 = 0;
                    }
                    int i14 = i13 | i5;
                    if (Math.abs(fArr[4]) <= 1.0E-9f) {
                        i7 = 0;
                    }
                    i7 |= i14;
                    c2 = '\r';
                    c = '\f';
                    c3 = 5;
                } else if (Math.abs(fArr[1]) > 1.0E-9f && Math.abs(fArr[4]) > 1.0E-9f) {
                    if (Math.abs(fArr[0]) > 1.0E-9f) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    int i15 = i13 | i4;
                    if (Math.abs(fArr[5]) > 1.0E-9f) {
                        i10 = 1;
                    }
                    int i16 = i15 | i10;
                    i10 = 1;
                    i7 = i16;
                } else {
                    i10 = -1;
                    c = 65535;
                    c2 = 65535;
                    c3 = 65535;
                }
                if (i7 != 0) {
                    LinkedHashMap linkedHashMap = nd3.a;
                    synchronized (nd3.class) {
                    }
                } else {
                    float f = fArr[i10];
                    float f2 = fArr[c];
                    if (Math.abs(f) + 1.0E-9f < 1.0f) {
                        float copySign = Math.copySign(u(Math.abs(f), i8), f);
                        nd3.b();
                        fArr[i10] = copySign;
                        fArr[c] = ((f - copySign) * 0.5f) + f2;
                    }
                    float f3 = fArr[c3];
                    float f4 = fArr[c2];
                    if (Math.abs(f3) + 1.0E-9f < 1.0f) {
                        float copySign2 = Math.copySign(u(Math.abs(f3), i9), f3);
                        nd3.b();
                        fArr[c3] = copySign2;
                        fArr[c2] = ((f3 - copySign2) * 0.5f) + f4;
                    }
                }
            }
            lh3 lh3Var = this.e;
            lh3Var.getClass();
            lh3Var.h.h("uTexTransformationMatrix", this.r);
            lh3 lh3Var2 = this.e;
            lh3Var2.getClass();
            e85 e85Var = this.d;
            int i17 = this.f;
            ew4 ew4Var2 = kz4Var.a;
            lh3Var2.c(e85Var, new l85(i17, -1, ew4Var2.A, ew4Var2.B), timestamp);
            ((kz4) this.s.remove()).getClass();
            nd3.c();
        }
    }

    public final void x() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        while (true) {
            int i = this.H;
            concurrentLinkedQueue = this.s;
            if (i <= 0) {
                break;
            }
            this.H = i - 1;
            this.n.updateTexImage();
            concurrentLinkedQueue.remove();
        }
        if (this.N != null && concurrentLinkedQueue.isEmpty()) {
            this.N.countDown();
        }
    }
}
