package defpackage;

import android.os.Handler;
public final class gw9 implements Runnable {
    public final byte a;
    public final nw9 b;
    public final qw9 c;

    public gw9(nw9 nw9Var, qw9 qw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
        this.c = qw9Var;
    }

    @Override
    public final void run() {
        ww9 ww9Var;
        switch (this.a) {
            case 0:
                nw9 nw9Var = this.b;
                qw9 qw9Var = this.c;
                nw9Var.getClass();
                gw9 gw9Var = new gw9(nw9Var, qw9Var, (byte) 3);
                Handler handler = nw9Var.n;
                if (handler != null) {
                    handler.post(gw9Var);
                    return;
                }
                return;
            case 1:
                nw9 nw9Var2 = this.b;
                qw9 qw9Var2 = this.c;
                nw9Var2.getClass();
                gw9 gw9Var2 = new gw9(nw9Var2, qw9Var2, (byte) 2);
                Handler handler2 = nw9Var2.n;
                if (handler2 != null) {
                    handler2.post(gw9Var2);
                    return;
                }
                return;
            case 2:
                nw9 nw9Var3 = this.b;
                qw9 qw9Var3 = this.c;
                if (nw9Var3.U && !nw9Var3.Y && nw9Var3.w == qw9Var3) {
                    nw9Var3.f();
                    if (nw9Var3.h0 == 0) {
                        nw9Var3.h0 = qw9Var3.e;
                    }
                    rw9 rw9Var = nw9Var3.j;
                    rw9Var.b("common A/V start completed: segmentElapsedMs=" + nw9.y(nw9Var3.E0));
                    gy9 gy9Var = (gy9) nw9Var3.k.b;
                    gy9Var.i.post(new rx9(gy9Var, (byte) 2));
                    return;
                }
                return;
            default:
                nw9 nw9Var4 = this.b;
                qw9 qw9Var4 = this.c;
                if (nw9Var4.U && !nw9Var4.Y && nw9Var4.w == qw9Var4 && nw9Var4.z != null && (ww9Var = nw9Var4.v) != null) {
                    try {
                        long j = qw9Var4.F;
                        if (j > 0) {
                            ww9Var.p = j;
                            ww9Var.Q = -1L;
                            ww9Var.R = 0L;
                            ww9Var.S = -1L;
                            ww9Var.q = Long.MAX_VALUE;
                            ww9Var.t0 = true;
                            rw9 rw9Var2 = nw9Var4.j;
                            rw9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + nw9.y(nw9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        nw9Var4.f();
                        nw9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
