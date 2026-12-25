package defpackage;
public final class gt1 extends o8 {
    public final wx1 p;

    public gt1(wx1 wx1Var, et1 et1Var) {
        super(et1Var, -2, -2);
        this.p = wx1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        wx1 wx1Var = this.p;
        if (wx1Var.o9 == this) {
            wx1Var.o9 = null;
            wx1Var.t9 = null;
            wx1Var.s9 = null;
            wx1Var.G0.R = true;
            if (wx1Var.p9) {
                wx1Var.E6(false, true, 0.0f);
            } else {
                wx1Var.p9 = true;
            }
            ju1 ju1Var = wx1Var.e0;
            if (ju1Var != null && ju1Var.getEditField() != null) {
                wx1Var.e0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
