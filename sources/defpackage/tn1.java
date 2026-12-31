package defpackage;
public final class tn1 implements pi7 {
    public final byte a;
    public final wu1 b;

    public tn1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                if (wu1Var.getParentActivity() != null && wu1Var.fragmentView != null && i > 0) {
                    j41.b0(wu1Var).m(i41.r, i, 0, 0, wu1Var.Na).j();
                    return;
                }
                return;
            case 1:
                wu1 wu1Var2 = this.b;
                if (i == 0) {
                    wu1Var2.J6 = false;
                    wu1Var2.ha();
                    return;
                }
                wu1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    wu1Var.Ud(true);
                    return;
                } else {
                    wu1Var.finishFragment();
                    return;
                }
        }
    }
}
