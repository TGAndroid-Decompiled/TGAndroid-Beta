package defpackage;
public final class br1 extends o8 {
    public final md9 p;
    public final gw1 q;

    public br1(gw1 gw1Var, ug1 ug1Var, md9 md9Var) {
        super(ug1Var, -2, -2);
        this.q = gw1Var;
        this.p = md9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        md9 md9Var = this.p;
        if (md9Var != null) {
            md9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        gw1 gw1Var = this.q;
        if (gw1Var.i9 == this) {
            e41 e41Var = e41.x;
            e41 e41Var2 = gw1Var.C1;
            if (e41Var == e41Var2 && e41Var2 != null) {
                e41Var2.b();
                gw1Var.C1 = null;
            }
            gw1Var.i9 = null;
            gw1Var.n9 = null;
            gw1Var.m9 = null;
            gw1Var.C0.R = true;
            if (gw1Var.j9) {
                gw1Var.x6(false, true, 0.0f);
            } else {
                gw1Var.j9 = true;
            }
            ws1 ws1Var = gw1Var.a0;
            if (ws1Var != null && ws1Var.getEditField() != null) {
                gw1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
