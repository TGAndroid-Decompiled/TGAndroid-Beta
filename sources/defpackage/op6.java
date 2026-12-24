package defpackage;

import org.telegram.messenger.a;
public final class op6 implements Runnable {
    public final byte a;
    public final eq6 b;
    public final iw5 c;

    public op6(eq6 eq6Var, iw5 iw5Var, byte b) {
        this.a = b;
        this.b = eq6Var;
        this.c = iw5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                eq6 eq6Var = this.b;
                iw5 iw5Var = this.c;
                if (eq6Var.K != null && eq6Var.getParentActivity() != null) {
                    try {
                        ((rq2) iw5Var).x();
                        ((sye) a.j()).initializeMaps(a.b);
                        ((rq2) eq6Var.K).m(new gy(eq6Var, (byte) 9));
                        eq6Var.A0 = true;
                        if (eq6Var.B0) {
                            ((rq2) eq6Var.K).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                eq6 eq6Var2 = this.b;
                iw5 iw5Var2 = this.c;
                try {
                    ((rq2) iw5Var2).x();
                } catch (Exception unused) {
                }
                cn.g3(new op6(eq6Var2, iw5Var2, (byte) 0));
                return;
        }
    }
}
