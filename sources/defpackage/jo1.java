package defpackage;
public final class jo1 implements zj7 {
    public final byte a;
    public final gw1 b;

    public jo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && i > 0) {
                    h41.b0(gw1Var).m(g41.r, i, 0, 0, gw1Var.Da).j();
                    return;
                }
                return;
            case 1:
                gw1 gw1Var2 = this.b;
                if (i == 0) {
                    gw1Var2.E6 = false;
                    gw1Var2.W9();
                    return;
                }
                gw1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    gw1Var.Bd(true);
                    return;
                } else {
                    gw1Var.finishFragment();
                    return;
                }
        }
    }
}
