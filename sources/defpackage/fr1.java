package defpackage;
public final class fr1 extends o8 {
    public final nc9 p;
    public final kw1 q;

    public fr1(kw1 kw1Var, sg1 sg1Var, nc9 nc9Var) {
        super(sg1Var, -2, -2);
        this.q = kw1Var;
        this.p = nc9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        nc9 nc9Var = this.p;
        if (nc9Var != null) {
            nc9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        kw1 kw1Var = this.q;
        if (kw1Var.i9 == this) {
            e41 e41Var = e41.x;
            e41 e41Var2 = kw1Var.C1;
            if (e41Var == e41Var2 && e41Var2 != null) {
                e41Var2.b();
                kw1Var.C1 = null;
            }
            kw1Var.i9 = null;
            kw1Var.n9 = null;
            kw1Var.m9 = null;
            kw1Var.C0.R = true;
            if (kw1Var.j9) {
                kw1Var.y6(false, true, 0.0f);
            } else {
                kw1Var.j9 = true;
            }
            ys1 ys1Var = kw1Var.a0;
            if (ys1Var != null && ys1Var.getEditField() != null) {
                kw1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
