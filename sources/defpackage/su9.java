package defpackage;

import android.os.Handler;
public final class su9 implements Runnable {
    public final byte a;
    public final cv9 b;

    public su9(cv9 cv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
    }

    @Override
    public final void run() {
        lv9 lv9Var;
        byte b = this.a;
        cv9 cv9Var = this.b;
        switch (b) {
            case 0:
                cv9Var.U = false;
                cv9Var.f();
                fv9 fv9Var = cv9Var.w;
                if (fv9Var != null) {
                    long p = fv9Var.p();
                    lv9 lv9Var2 = cv9Var.v;
                    if (lv9Var2 != null && p != Long.MAX_VALUE) {
                        lv9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = lv9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(lv9Var2.y0);
                        }
                    }
                }
                cv9Var.k();
                fv9 fv9Var2 = cv9Var.w;
                if (fv9Var2 != null) {
                    fv9Var2.u();
                    cv9Var.w = null;
                }
                cv9Var.Y = false;
                ww9 ww9Var = (ww9) cv9Var.k.b;
                ww9Var.i.post(new gw9(ww9Var, (byte) 3));
                return;
            case 1:
                cv9Var.H();
                return;
            case 2:
                cv9Var.r();
                return;
            case 3:
                int x = cv9Var.x();
                if (x != cv9Var.D0 && (lv9Var = cv9Var.v) != null) {
                    cv9Var.D0 = x;
                    lv9Var.s0 = x;
                    Handler handler2 = lv9Var.u;
                    if (lv9Var.r0 && handler2 != null) {
                        handler2.post(new jh7(lv9Var, x, (byte) 19));
                    }
                    gv9 gv9Var = cv9Var.j;
                    gv9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                cv9Var.c0();
                return;
            case 5:
                cv9Var.d0 = true;
                Handler handler3 = cv9Var.n;
                if (handler3 != null) {
                    handler3.post(new su9(cv9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                cv9Var.W();
                return;
            case 7:
                fv9 fv9Var3 = cv9Var.x;
                if (cv9Var.U && !cv9Var.Y && fv9Var3 != null && cv9Var.w == fv9Var3) {
                    cv9Var.x = null;
                    cv9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (cv9Var.U && !cv9Var.Y && !cv9Var.d0 && cv9Var.z != null) {
                    gv9 gv9Var2 = cv9Var.j;
                    gv9Var2.b("active camera first frame timeout: dualActive=" + cv9Var.m0 + ", captureFrames=" + cv9Var.Z0 + ", retried=" + cv9Var.e0 + ", segmentElapsedMs=" + cv9.y(cv9Var.E0));
                    if (!cv9Var.e0) {
                        cv9Var.e0 = true;
                        if (cv9Var.m0) {
                            cv9Var.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            cv9Var.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (cv9Var.m0 && cv9Var.M > 0.0f) {
                    if (cv9Var.U && !cv9Var.V && cv9Var.z != null && cv9Var.n0) {
                        cv9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                cv9Var.a();
                return;
        }
    }
}
