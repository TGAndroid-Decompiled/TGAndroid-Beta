package defpackage;
public final class rr1 extends o8 {
    public final gw1 p;

    public rr1(gw1 gw1Var, or1 or1Var) {
        super(or1Var, -2, -2);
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
