package defpackage;
public final class co1 implements hh7 {
    public final byte a;
    public final zv1 b;

    public co1(zv1 zv1Var, byte b) {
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
                    d41.b0(zv1Var).m(c41.r, i, 0, 0, zv1Var.Ca).j();
                    return;
                }
                return;
            case 1:
                zv1 zv1Var2 = this.b;
                if (i == 0) {
                    zv1Var2.E6 = false;
                    zv1Var2.X9();
                    return;
                }
                zv1Var2.J(i, 0, 0, 0, false, true);
                return;
            default:
                if (i == 0) {
                    zv1Var.Ad(true);
                    return;
                } else {
                    zv1Var.finishFragment();
                    return;
                }
        }
    }
}
