package defpackage;

import android.os.Handler;
public final class ps9 implements Runnable {
    public final byte a;
    public final at9 b;

    public ps9(at9 at9Var, byte b) {
        this.a = b;
        this.b = at9Var;
    }

    @Override
    public final void run() {
        jt9 jt9Var;
        dt9 dt9Var;
        boolean z;
        byte b = this.a;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                at9Var.U = false;
                at9Var.f();
                dt9 dt9Var2 = at9Var.w;
                if (dt9Var2 != null) {
                    long p = dt9Var2.p();
                    jt9 jt9Var2 = at9Var.v;
                    if (jt9Var2 != null && p != Long.MAX_VALUE) {
                        jt9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = jt9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(jt9Var2.y0);
                        }
                    }
                }
                at9Var.j();
                dt9 dt9Var3 = at9Var.w;
                if (dt9Var3 != null) {
                    dt9Var3.u();
                    at9Var.w = null;
                }
                at9Var.Y = false;
                tu9 tu9Var = (tu9) at9Var.k.b;
                tu9Var.i.post(new eu9(tu9Var, (byte) 3));
                return;
            case 1:
                at9Var.G();
                return;
            case 2:
                at9Var.q();
                return;
            case 3:
                int w = at9Var.w();
                if (w != at9Var.B0 && (jt9Var = at9Var.v) != null) {
                    at9Var.B0 = w;
                    jt9Var.s0 = w;
                    Handler handler2 = jt9Var.u;
                    if (jt9Var.r0 && handler2 != null) {
                        handler2.post(new oi7(jt9Var, w, (byte) 16));
                    }
                    et9 et9Var = at9Var.j;
                    et9Var.b("display rotation applied: degrees=" + w);
                    return;
                }
                return;
            case 4:
                at9Var.a0();
                return;
            case 5:
                Handler handler3 = at9Var.n;
                if (handler3 != null) {
                    handler3.post(new ps9(at9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (at9Var.U && at9Var.z != null && (dt9Var = at9Var.w) != null) {
                    synchronized (dt9Var) {
                        z = dt9Var.E;
                    }
                    if (!z) {
                        try {
                            dt9 dt9Var4 = at9Var.w;
                            at9Var.x = dt9Var4;
                            Handler handler4 = at9Var.n;
                            if (handler4 != null) {
                                handler4.removeCallbacks(at9Var.k1);
                                handler4.postDelayed(at9Var.k1, 3000L);
                            }
                            dt9Var4.t(new ss9(at9Var, dt9Var4, (byte) 0), new ss9(at9Var, dt9Var4, (byte) 1));
                            et9 et9Var2 = at9Var.j;
                            et9Var2.b("first camera frame received; audio startup requested: segmentElapsedMs=" + at9.x(at9Var.C0));
                            return;
                        } catch (RuntimeException e) {
                            at9Var.f();
                            at9Var.M(e);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 7:
                dt9 dt9Var5 = at9Var.x;
                if (at9Var.U && !at9Var.Y && dt9Var5 != null && at9Var.w == dt9Var5) {
                    at9Var.x = null;
                    at9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            default:
                if (at9Var.k0 && at9Var.M > 0.0f) {
                    if (at9Var.U && !at9Var.V && at9Var.z != null && at9Var.l0) {
                        at9Var.v("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                at9Var.a();
                return;
        }
    }
}
