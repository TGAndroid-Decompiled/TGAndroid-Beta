package defpackage;
public final class it1 extends o8 {
    public final yx1 p;

    public it1(yx1 yx1Var, gt1 gt1Var) {
        super(gt1Var, -2, -2);
        this.p = yx1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yx1 yx1Var = this.p;
        if (yx1Var.o9 == this) {
            yx1Var.o9 = null;
            yx1Var.t9 = null;
            yx1Var.s9 = null;
            yx1Var.G0.R = true;
            if (yx1Var.p9) {
                yx1Var.E6(false, true, 0.0f);
            } else {
                yx1Var.p9 = true;
            }
            lu1 lu1Var = yx1Var.e0;
            if (lu1Var != null && lu1Var.getEditField() != null) {
                yx1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
