package defpackage;
public final class sr1 extends m8 {
    public final yv1 p;

    public sr1(yv1 yv1Var, qr1 qr1Var) {
        super(qr1Var, -2, -2);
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
            ts1 ts1Var = yv1Var.e0;
            if (ts1Var != null && ts1Var.getEditField() != null) {
                yv1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
