package defpackage;
public final class fo1 implements ij7 {
    public final byte a;
    public final cw1 b;

    public fo1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                if (cw1Var.getParentActivity() != null && cw1Var.fragmentView != null && i > 0) {
                    c41.b0(cw1Var).m(b41.r, i, 0, 0, cw1Var.Da).j();
                    return;
                }
                return;
            case 1:
                cw1 cw1Var2 = this.b;
                if (i == 0) {
                    cw1Var2.E6 = false;
                    cw1Var2.W9();
                    return;
                }
                cw1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    cw1Var.zd(true);
                    return;
                } else {
                    cw1Var.finishFragment();
                    return;
                }
        }
    }
}
