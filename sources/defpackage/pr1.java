package defpackage;
public final class pr1 extends o8 {
    public final gw1 p;

    public pr1(gw1 gw1Var, nr1 nr1Var) {
        super(nr1Var, -2, -2);
        this.p = gw1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        gw1 gw1Var = this.p;
        if (gw1Var.i9 == this) {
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
