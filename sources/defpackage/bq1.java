package defpackage;
public final class bq1 implements js7 {
    public final byte a;
    public final wx1 b;

    public bq1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                if (wx1Var.getParentActivity() != null && wx1Var.fragmentView != null && i > 0) {
                    b61.b0(wx1Var).m(a61.r, i, 0, 0, wx1Var.Ma).j();
                    return;
                }
                return;
            case 1:
                wx1 wx1Var2 = this.b;
                if (i == 0) {
                    wx1Var2.I6 = false;
                    wx1Var2.ea();
                    return;
                }
                wx1Var2.l(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    wx1Var.Od(true);
                    return;
                } else {
                    wx1Var.finishFragment();
                    return;
                }
        }
    }
}
