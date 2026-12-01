package defpackage;

import android.os.Handler;
public final class cs9 implements Runnable {
    public final byte a;
    public final ks9 b;
    public final ns9 c;

    public cs9(ks9 ks9Var, ns9 ns9Var, byte b) {
        this.a = b;
        this.b = ks9Var;
        this.c = ns9Var;
    }

    @Override
    public final void run() {
        ts9 ts9Var;
        switch (this.a) {
            case 0:
                ks9 ks9Var = this.b;
                cs9 cs9Var = new cs9(ks9Var, this.c, (byte) 3);
                Handler handler = ks9Var.n;
                if (handler != null) {
                    handler.post(cs9Var);
                    return;
                }
                return;
            case 1:
                ks9 ks9Var2 = this.b;
                cs9 cs9Var2 = new cs9(ks9Var2, this.c, (byte) 2);
                Handler handler2 = ks9Var2.n;
                if (handler2 != null) {
                    handler2.post(cs9Var2);
                    return;
                }
                return;
            case 2:
                ks9 ks9Var3 = this.b;
                ns9 ns9Var = this.c;
                if (ks9Var3.U && !ks9Var3.Y && ks9Var3.w == ns9Var) {
                    ks9Var3.f();
                    if (ks9Var3.f0 == 0) {
                        ks9Var3.f0 = ns9Var.e;
                    }
                    os9 os9Var = ks9Var3.j;
                    os9Var.b("common A/V start completed: segmentElapsedMs=" + ks9.x(ks9Var3.C0));
                    du9 du9Var = (du9) ks9Var3.k.b;
                    du9Var.i.post(new ot9(du9Var, (byte) 2));
                    return;
                }
                return;
            default:
                ks9 ks9Var4 = this.b;
                ns9 ns9Var2 = this.c;
                if (ks9Var4.U && !ks9Var4.Y && ks9Var4.w == ns9Var2 && ks9Var4.z != null && (ts9Var = ks9Var4.v) != null) {
                    try {
                        long j = ns9Var2.F;
                        if (j > 0) {
                            ts9Var.p = j;
                            ts9Var.Q = -1L;
                            ts9Var.R = 0L;
                            ts9Var.S = -1L;
                            ts9Var.q = Long.MAX_VALUE;
                            ts9Var.t0 = true;
                            os9 os9Var2 = ks9Var4.j;
                            os9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + ks9.x(ks9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        ks9Var4.f();
                        ks9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
