package defpackage;
public final class ct1 extends o8 {
    public final rx1 p;

    public ct1(rx1 rx1Var, at1 at1Var) {
        super(at1Var, -2, -2);
        this.p = rx1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        rx1 rx1Var = this.p;
        if (rx1Var.p9 == this) {
            rx1Var.p9 = null;
            rx1Var.u9 = null;
            rx1Var.t9 = null;
            rx1Var.G0.R = true;
            if (rx1Var.q9) {
                rx1Var.F6(false, true, 0.0f);
            } else {
                rx1Var.q9 = true;
            }
            eu1 eu1Var = rx1Var.e0;
            if (eu1Var != null && eu1Var.getEditField() != null) {
                rx1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
