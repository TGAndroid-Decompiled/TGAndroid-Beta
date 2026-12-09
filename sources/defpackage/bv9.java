package defpackage;

import android.os.Handler;
public final class bv9 implements Runnable {
    public final byte a;
    public final mv9 b;

    public bv9(mv9 mv9Var, byte b) {
        this.a = b;
        this.b = mv9Var;
    }

    @Override
    public final void run() {
        vv9 vv9Var;
        byte b = this.a;
        mv9 mv9Var = this.b;
        switch (b) {
            case 0:
                mv9Var.U = false;
                mv9Var.f();
                pv9 pv9Var = mv9Var.w;
                if (pv9Var != null) {
                    long p = pv9Var.p();
                    vv9 vv9Var2 = mv9Var.v;
                    if (vv9Var2 != null && p != Long.MAX_VALUE) {
                        vv9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = vv9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(vv9Var2.y0);
                        }
                    }
                }
                mv9Var.k();
                pv9 pv9Var2 = mv9Var.w;
                if (pv9Var2 != null) {
                    pv9Var2.u();
                    mv9Var.w = null;
                }
                mv9Var.Y = false;
                fx9 fx9Var = (fx9) mv9Var.k.b;
                fx9Var.i.post(new qw9(fx9Var, (byte) 3));
                return;
            case 1:
                mv9Var.H();
                return;
            case 2:
                mv9Var.r();
                return;
            case 3:
                int x = mv9Var.x();
                if (x != mv9Var.D0 && (vv9Var = mv9Var.v) != null) {
                    mv9Var.D0 = x;
                    vv9Var.s0 = x;
                    Handler handler2 = vv9Var.u;
                    if (vv9Var.r0 && handler2 != null) {
                        handler2.post(new xh7(vv9Var, x, (byte) 19));
                    }
                    qv9 qv9Var = mv9Var.j;
                    qv9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                mv9Var.c0();
                return;
            case 5:
                mv9Var.d0 = true;
                Handler handler3 = mv9Var.n;
                if (handler3 != null) {
                    handler3.post(new bv9(mv9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                mv9Var.W();
                return;
            case 7:
                pv9 pv9Var3 = mv9Var.x;
                if (mv9Var.U && !mv9Var.Y && pv9Var3 != null && mv9Var.w == pv9Var3) {
                    mv9Var.x = null;
                    mv9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (mv9Var.U && !mv9Var.Y && !mv9Var.d0 && mv9Var.z != null) {
                    qv9 qv9Var2 = mv9Var.j;
                    qv9Var2.b("active camera first frame timeout: dualActive=" + mv9Var.m0 + ", captureFrames=" + mv9Var.Z0 + ", retried=" + mv9Var.e0 + ", segmentElapsedMs=" + mv9.y(mv9Var.E0));
                    if (!mv9Var.e0) {
                        mv9Var.e0 = true;
                        if (mv9Var.m0) {
                            mv9Var.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            mv9Var.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (mv9Var.m0 && mv9Var.M > 0.0f) {
                    if (mv9Var.U && !mv9Var.V && mv9Var.z != null && mv9Var.n0) {
                        mv9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                mv9Var.a();
                return;
        }
    }
}
