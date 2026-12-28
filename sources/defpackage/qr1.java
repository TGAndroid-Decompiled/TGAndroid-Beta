package defpackage;
public final class qr1 extends m8 {
    public final yv1 p;

    public qr1(yv1 yv1Var, or1 or1Var) {
        super(or1Var, -2, -2);
        this.p = yv1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.p;
        if (yv1Var.p9 == this) {
            yv1Var.p9 = null;
            yv1Var.u9 = null;
            yv1Var.t9 = null;
            yv1Var.G0.R = true;
            if (yv1Var.q9) {
                yv1Var.F6(false, true, 0.0f);
            } else {
                yv1Var.q9 = true;
            }
            rs1 rs1Var = yv1Var.e0;
            if (rs1Var != null && rs1Var.getEditField() != null) {
                yv1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
