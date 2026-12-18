package defpackage;
public final class fp1 implements lr7 {
    public final byte a;
    public final zw1 b;

    public fp1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                if (zw1Var.getParentActivity() != null && zw1Var.fragmentView != null && i > 0) {
                    d51.b0(zw1Var).m(c51.r, i, 0, 0, zw1Var.Ka).j();
                    return;
                }
                return;
            case 1:
                zw1 zw1Var2 = this.b;
                if (i == 0) {
                    zw1Var2.H6 = false;
                    zw1Var2.aa();
                    return;
                }
                zw1Var2.l(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    zw1Var.Hd(true);
                    return;
                } else {
                    zw1Var.finishFragment();
                    return;
                }
        }
    }
}
