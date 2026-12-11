package defpackage;
public final class lo1 implements sk7 {
    public final byte a;
    public final hw1 b;

    public lo1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                if (hw1Var.getParentActivity() != null && hw1Var.fragmentView != null && i > 0) {
                    m41.b0(hw1Var).m(l41.r, i, 0, 0, hw1Var.Ha).j();
                    return;
                }
                return;
            case 1:
                hw1 hw1Var2 = this.b;
                if (i == 0) {
                    hw1Var2.E6 = false;
                    hw1Var2.X9();
                    return;
                }
                hw1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    hw1Var.Cd(true);
                    return;
                } else {
                    hw1Var.finishFragment();
                    return;
                }
        }
    }
}
