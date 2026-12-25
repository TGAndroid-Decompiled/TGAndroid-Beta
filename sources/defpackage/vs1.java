package defpackage;
public final class vs1 extends o8 {
    public final bl9 p;
    public final wx1 q;

    public vs1(wx1 wx1Var, ki1 ki1Var, bl9 bl9Var) {
        super(ki1Var, -2, -2);
        this.q = wx1Var;
        this.p = bl9Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        bl9 bl9Var = this.p;
        if (bl9Var != null) {
            bl9Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        wx1 wx1Var = this.q;
        if (wx1Var.o9 == this) {
            u51 u51Var = u51.x;
            u51 u51Var2 = wx1Var.G1;
            if (u51Var == u51Var2 && u51Var2 != null) {
                u51Var2.b();
                wx1Var.G1 = null;
            }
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
