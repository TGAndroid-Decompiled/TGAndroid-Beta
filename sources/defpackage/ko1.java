package defpackage;
public final class ko1 implements tl7 {
    public final byte a;
    public final gw1 b;

    public ko1(gw1 gw1Var, byte b) {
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
                    m41.b0(gw1Var).m(l41.r, i, 0, 0, gw1Var.Ga).j();
                    return;
                }
                return;
            case 1:
                gw1 gw1Var2 = this.b;
                if (i == 0) {
                    gw1Var2.E6 = false;
                    gw1Var2.T9();
                    return;
                }
                gw1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    gw1Var.Ad(true);
                    return;
                } else {
                    gw1Var.finishFragment();
                    return;
                }
        }
    }
}
