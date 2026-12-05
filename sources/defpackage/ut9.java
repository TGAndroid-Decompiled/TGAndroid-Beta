package defpackage;

import android.os.Handler;
public final class ut9 implements Runnable {
    public final byte a;
    public final fu9 b;

    public ut9(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override
    public final void run() {
        ou9 ou9Var;
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                fu9Var.U = false;
                fu9Var.f();
                iu9 iu9Var = fu9Var.w;
                if (iu9Var != null) {
                    long p = iu9Var.p();
                    ou9 ou9Var2 = fu9Var.v;
                    if (ou9Var2 != null && p != Long.MAX_VALUE) {
                        ou9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ou9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ou9Var2.y0);
                        }
                    }
                }
                fu9Var.k();
                iu9 iu9Var2 = fu9Var.w;
                if (iu9Var2 != null) {
                    iu9Var2.u();
                    fu9Var.w = null;
                }
                fu9Var.Y = false;
                yv9 yv9Var = (yv9) fu9Var.k.b;
                yv9Var.i.post(new jv9(yv9Var, (byte) 3));
                return;
            case 1:
                fu9Var.H();
                return;
            case 2:
                fu9Var.r();
                return;
            case 3:
                int x = fu9Var.x();
                if (x != fu9Var.D0 && (ou9Var = fu9Var.v) != null) {
                    fu9Var.D0 = x;
                    ou9Var.s0 = x;
                    Handler handler2 = ou9Var.u;
                    if (ou9Var.r0 && handler2 != null) {
                        handler2.post(new yi7(ou9Var, x, (byte) 18));
                    }
                    ju9 ju9Var = fu9Var.j;
                    ju9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                fu9Var.c0();
                return;
            case 5:
                fu9Var.d0 = true;
                Handler handler3 = fu9Var.n;
                if (handler3 != null) {
                    handler3.post(new ut9(fu9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                fu9Var.W();
                return;
            case 7:
                iu9 iu9Var3 = fu9Var.x;
                if (fu9Var.U && !fu9Var.Y && iu9Var3 != null && fu9Var.w == iu9Var3) {
                    fu9Var.x = null;
                    fu9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (fu9Var.U && !fu9Var.Y && !fu9Var.d0 && fu9Var.z != null) {
                    ju9 ju9Var2 = fu9Var.j;
                    ju9Var2.b("active camera first frame timeout: dualActive=" + fu9Var.m0 + ", captureFrames=" + fu9Var.Z0 + ", retried=" + fu9Var.e0 + ", segmentElapsedMs=" + fu9.y(fu9Var.E0));
                    if (!fu9Var.e0) {
                        fu9Var.e0 = true;
                        if (fu9Var.m0) {
                            fu9Var.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            fu9Var.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (fu9Var.m0 && fu9Var.M > 0.0f) {
                    if (fu9Var.U && !fu9Var.V && fu9Var.z != null && fu9Var.n0) {
                        fu9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                fu9Var.a();
                return;
        }
    }
}
