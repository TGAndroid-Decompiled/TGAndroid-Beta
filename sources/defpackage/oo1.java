package defpackage;
public final class oo1 implements vm7 {
    public final byte a;
    public final yv1 b;

    public oo1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null && i > 0) {
                    v41.b0(yv1Var).m(u41.r, i, 0, 0, yv1Var.Na).j();
                    return;
                }
                return;
            case 1:
                yv1 yv1Var2 = this.b;
                if (i == 0) {
                    yv1Var2.J6 = false;
                    yv1Var2.ha();
                    return;
                }
                yv1Var2.l(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    yv1Var.Ud(true);
                    return;
                } else {
                    yv1Var.finishFragment();
                    return;
                }
        }
    }
}
