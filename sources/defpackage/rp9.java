package defpackage;

import android.os.Handler;
public final class rp9 implements Runnable {
    public final byte a;
    public final yp9 b;
    public final bq9 c;

    public rp9(yp9 yp9Var, bq9 bq9Var, byte b) {
        this.a = b;
        this.b = yp9Var;
        this.c = bq9Var;
    }

    @Override
    public final void run() {
        hq9 hq9Var;
        switch (this.a) {
            case 0:
                yp9 yp9Var = this.b;
                rp9 rp9Var = new rp9(yp9Var, this.c, (byte) 3);
                Handler handler = yp9Var.n;
                if (handler != null) {
                    handler.post(rp9Var);
                    return;
                }
                return;
            case 1:
                yp9 yp9Var2 = this.b;
                rp9 rp9Var2 = new rp9(yp9Var2, this.c, (byte) 2);
                Handler handler2 = yp9Var2.n;
                if (handler2 != null) {
                    handler2.post(rp9Var2);
                    return;
                }
                return;
            case 2:
                yp9 yp9Var3 = this.b;
                bq9 bq9Var = this.c;
                if (yp9Var3.U && !yp9Var3.Y && yp9Var3.w == bq9Var) {
                    yp9Var3.f();
                    if (yp9Var3.f0 == 0) {
                        yp9Var3.f0 = bq9Var.e;
                    }
                    cq9 cq9Var = yp9Var3.j;
                    cq9Var.b("common A/V start completed: segmentElapsedMs=" + yp9.x(yp9Var3.C0));
                    tr9 tr9Var = (tr9) yp9Var3.k.b;
                    tr9Var.i.post(new er9(tr9Var, (byte) 2));
                    return;
                }
                return;
            default:
                yp9 yp9Var4 = this.b;
                bq9 bq9Var2 = this.c;
                if (yp9Var4.U && !yp9Var4.Y && yp9Var4.w == bq9Var2 && yp9Var4.z != null && (hq9Var = yp9Var4.v) != null) {
                    try {
                        long j = bq9Var2.F;
                        if (j > 0) {
                            hq9Var.p = j;
                            hq9Var.Q = -1L;
                            hq9Var.R = 0L;
                            hq9Var.S = -1L;
                            hq9Var.q = Long.MAX_VALUE;
                            hq9Var.t0 = true;
                            cq9 cq9Var2 = yp9Var4.j;
                            cq9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + yp9.x(yp9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        yp9Var4.f();
                        yp9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
