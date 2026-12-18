package defpackage;

import org.telegram.messenger.a;
public final class fo6 implements Runnable {
    public final byte a;
    public final vo6 b;
    public final bv5 c;

    public fo6(vo6 vo6Var, bv5 bv5Var, byte b) {
        this.a = b;
        this.b = vo6Var;
        this.c = bv5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vo6 vo6Var = this.b;
                bv5 bv5Var = this.c;
                if (vo6Var.K != null && vo6Var.getParentActivity() != null) {
                    try {
                        ((pp2) bv5Var).x();
                        ((ewe) a.j()).initializeMaps(a.b);
                        ((pp2) vo6Var.K).p(new fx(vo6Var, (byte) 9));
                        vo6Var.A0 = true;
                        if (vo6Var.B0) {
                            ((pp2) vo6Var.K).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                vo6 vo6Var2 = this.b;
                bv5 bv5Var2 = this.c;
                try {
                    ((pp2) bv5Var2).x();
                } catch (Exception unused) {
                }
                cm.f3(new fo6(vo6Var2, bv5Var2, (byte) 0));
                return;
        }
    }
}
