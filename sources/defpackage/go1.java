package defpackage;
public final class go1 implements xm7 {
    public final byte a;
    public final zv1 b;

    public go1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && i > 0) {
                    j41.b0(zv1Var).m(i41.r, i, 0, 0, zv1Var.Ia).j();
                    return;
                }
                return;
            case 1:
                zv1 zv1Var2 = this.b;
                if (i == 0) {
                    zv1Var2.F6 = false;
                    zv1Var2.V9();
                    return;
                }
                zv1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    zv1Var.Ed(true);
                    return;
                } else {
                    zv1Var.finishFragment();
                    return;
                }
        }
    }
}
