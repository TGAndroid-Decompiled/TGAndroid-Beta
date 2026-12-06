package defpackage;
public final class ar1 extends o8 {
    public final ib9 p;
    public final gw1 q;

    public ar1(gw1 gw1Var, og1 og1Var, ib9 ib9Var) {
        super(og1Var, -2, -2);
        this.q = gw1Var;
        this.p = ib9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        ib9 ib9Var = this.p;
        if (ib9Var != null) {
            ib9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        gw1 gw1Var = this.q;
        if (gw1Var.i9 == this) {
            z31 z31Var = z31.x;
            z31 z31Var2 = gw1Var.C1;
            if (z31Var == z31Var2 && z31Var2 != null) {
                z31Var2.b();
                gw1Var.C1 = null;
            }
            gw1Var.i9 = null;
            gw1Var.n9 = null;
            gw1Var.m9 = null;
            gw1Var.C0.R = true;
            if (gw1Var.j9) {
                gw1Var.y6(false, true, 0.0f);
            } else {
                gw1Var.j9 = true;
            }
            ts1 ts1Var = gw1Var.a0;
            if (ts1Var != null && ts1Var.getEditField() != null) {
                gw1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
