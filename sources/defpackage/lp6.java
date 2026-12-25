package defpackage;

import org.telegram.messenger.a;
public final class lp6 implements Runnable {
    public final byte a;
    public final bq6 b;
    public final ew5 c;

    public lp6(bq6 bq6Var, ew5 ew5Var, byte b) {
        this.a = b;
        this.b = bq6Var;
        this.c = ew5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bq6 bq6Var = this.b;
                ew5 ew5Var = this.c;
                if (bq6Var.K != null && bq6Var.getParentActivity() != null) {
                    try {
                        ((pq2) ew5Var).x();
                        ((jxe) a.j()).initializeMaps(a.b);
                        ((pq2) bq6Var.K).m(new gy(bq6Var, (byte) 9));
                        bq6Var.A0 = true;
                        if (bq6Var.B0) {
                            ((pq2) bq6Var.K).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                bq6 bq6Var2 = this.b;
                ew5 ew5Var2 = this.c;
                try {
                    ((pq2) ew5Var2).x();
                } catch (Exception unused) {
                }
                cn.g3(new lp6(bq6Var2, ew5Var2, (byte) 0));
                return;
        }
    }
}
