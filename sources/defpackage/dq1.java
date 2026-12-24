package defpackage;
public final class dq1 implements xs7 {
    public final byte a;
    public final yx1 b;

    public dq1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                if (yx1Var.getParentActivity() != null && yx1Var.fragmentView != null && i > 0) {
                    d61.b0(yx1Var).m(c61.r, i, 0, 0, yx1Var.Ma).j();
                    return;
                }
                return;
            case 1:
                yx1 yx1Var2 = this.b;
                if (i == 0) {
                    yx1Var2.I6 = false;
                    yx1Var2.da();
                    return;
                }
                yx1Var2.l(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    yx1Var.Nd(true);
                    return;
                } else {
                    yx1Var.finishFragment();
                    return;
                }
        }
    }
}
