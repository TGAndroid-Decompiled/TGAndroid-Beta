package defpackage;

import android.os.Handler;
public final class ur9 implements Runnable {
    public final byte a;
    public final fs9 b;

    public ur9(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    @Override
    public final void run() {
        ps9 ps9Var;
        is9 is9Var;
        boolean z;
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.U = false;
                fs9Var.f();
                is9 is9Var2 = fs9Var.w;
                if (is9Var2 != null) {
                    long p = is9Var2.p();
                    ps9 ps9Var2 = fs9Var.v;
                    if (ps9Var2 != null && p != Long.MAX_VALUE) {
                        ps9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ps9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ps9Var2.y0);
                        }
                    }
                }
                fs9Var.j();
                is9 is9Var3 = fs9Var.w;
                if (is9Var3 != null) {
                    is9Var3.u();
                    fs9Var.w = null;
                }
                fs9Var.Y = false;
                zt9 zt9Var = (zt9) fs9Var.k.b;
                zt9Var.i.post(new kt9(zt9Var, (byte) 3));
                return;
            case 1:
                fs9Var.G();
                return;
            case 2:
                fs9Var.q();
                return;
            case 3:
                int w = fs9Var.w();
                if (w != fs9Var.B0 && (ps9Var = fs9Var.v) != null) {
                    fs9Var.B0 = w;
                    ps9Var.s0 = w;
                    Handler handler2 = ps9Var.u;
                    if (ps9Var.r0 && handler2 != null) {
                        handler2.post(new yh7(ps9Var, w, (byte) 15));
                    }
                    js9 js9Var = fs9Var.j;
                    js9Var.b("display rotation applied: degrees=" + w);
                    return;
                }
                return;
            case 4:
                fs9Var.a0();
                return;
            case 5:
                Handler handler3 = fs9Var.n;
                if (handler3 != null) {
                    handler3.post(new ur9(fs9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (fs9Var.U && fs9Var.z != null && (is9Var = fs9Var.w) != null) {
                    synchronized (is9Var) {
                        z = is9Var.E;
                    }
                    if (!z) {
                        try {
                            is9 is9Var4 = fs9Var.w;
                            fs9Var.x = is9Var4;
                            Handler handler4 = fs9Var.n;
                            if (handler4 != null) {
                                handler4.removeCallbacks(fs9Var.k1);
                                handler4.postDelayed(fs9Var.k1, 3000L);
                            }
                            is9Var4.t(new xr9(fs9Var, is9Var4, (byte) 0), new xr9(fs9Var, is9Var4, (byte) 1));
                            js9 js9Var2 = fs9Var.j;
                            js9Var2.b("first camera frame received; audio startup requested: segmentElapsedMs=" + fs9.x(fs9Var.C0));
                            return;
                        } catch (RuntimeException e) {
                            fs9Var.f();
                            fs9Var.M(e);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 7:
                is9 is9Var5 = fs9Var.x;
                if (fs9Var.U && !fs9Var.Y && is9Var5 != null && fs9Var.w == is9Var5) {
                    fs9Var.x = null;
                    fs9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            default:
                if (fs9Var.k0 && fs9Var.M > 0.0f) {
                    if (fs9Var.U && !fs9Var.V && fs9Var.z != null && fs9Var.l0) {
                        fs9Var.v("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                fs9Var.a();
                return;
        }
    }
}
