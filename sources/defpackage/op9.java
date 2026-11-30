package defpackage;

import android.os.Handler;
public final class op9 implements Runnable {
    public final byte a;
    public final yp9 b;

    public op9(yp9 yp9Var, byte b) {
        this.a = b;
        this.b = yp9Var;
    }

    @Override
    public final void run() {
        hq9 hq9Var;
        bq9 bq9Var;
        boolean z;
        byte b = this.a;
        yp9 yp9Var = this.b;
        switch (b) {
            case 0:
                yp9Var.U = false;
                yp9Var.f();
                bq9 bq9Var2 = yp9Var.w;
                if (bq9Var2 != null) {
                    long p = bq9Var2.p();
                    hq9 hq9Var2 = yp9Var.v;
                    if (hq9Var2 != null && p != Long.MAX_VALUE) {
                        hq9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = hq9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(hq9Var2.y0);
                        }
                    }
                }
                yp9Var.j();
                bq9 bq9Var3 = yp9Var.w;
                if (bq9Var3 != null) {
                    bq9Var3.u();
                    yp9Var.w = null;
                }
                yp9Var.Y = false;
                tr9 tr9Var = (tr9) yp9Var.k.b;
                tr9Var.i.post(new er9(tr9Var, (byte) 3));
                return;
            case 1:
                yp9Var.G();
                return;
            case 2:
                yp9Var.q();
                return;
            case 3:
                int w = yp9Var.w();
                if (w != yp9Var.B0 && (hq9Var = yp9Var.v) != null) {
                    yp9Var.B0 = w;
                    hq9Var.s0 = w;
                    Handler handler2 = hq9Var.u;
                    if (hq9Var.r0 && handler2 != null) {
                        handler2.post(new vf7(hq9Var, w, (byte) 16));
                    }
                    cq9 cq9Var = yp9Var.j;
                    cq9Var.b("display rotation applied: degrees=" + w);
                    return;
                }
                return;
            case 4:
                yp9Var.a0();
                return;
            case 5:
                Handler handler3 = yp9Var.n;
                if (handler3 != null) {
                    handler3.post(new op9(yp9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (yp9Var.U && yp9Var.z != null && (bq9Var = yp9Var.w) != null) {
                    synchronized (bq9Var) {
                        z = bq9Var.E;
                    }
                    if (!z) {
                        try {
                            bq9 bq9Var4 = yp9Var.w;
                            yp9Var.x = bq9Var4;
                            Handler handler4 = yp9Var.n;
                            if (handler4 != null) {
                                handler4.removeCallbacks(yp9Var.k1);
                                handler4.postDelayed(yp9Var.k1, 3000L);
                            }
                            bq9Var4.t(new rp9(yp9Var, bq9Var4, (byte) 0), new rp9(yp9Var, bq9Var4, (byte) 1));
                            cq9 cq9Var2 = yp9Var.j;
                            cq9Var2.b("first camera frame received; audio startup requested: segmentElapsedMs=" + yp9.x(yp9Var.C0));
                            return;
                        } catch (RuntimeException e) {
                            yp9Var.f();
                            yp9Var.M(e);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 7:
                bq9 bq9Var5 = yp9Var.x;
                if (yp9Var.U && !yp9Var.Y && bq9Var5 != null && yp9Var.w == bq9Var5) {
                    yp9Var.x = null;
                    yp9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            default:
                if (yp9Var.k0 && yp9Var.M > 0.0f) {
                    if (yp9Var.U && !yp9Var.V && yp9Var.z != null && yp9Var.l0) {
                        yp9Var.v("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                yp9Var.a();
                return;
        }
    }
}
