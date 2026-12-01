package defpackage;
public final class qn1 implements oi7 {
    public final byte a;
    public final ov1 b;

    public qn1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && i > 0) {
                    p31.b0(ov1Var).m(o31.r, i, 0, 0, ov1Var.Da).j();
                    return;
                }
                return;
            case 1:
                ov1 ov1Var2 = this.b;
                if (i == 0) {
                    ov1Var2.E6 = false;
                    ov1Var2.W9();
                    return;
                }
                ov1Var2.K(i, 0, 0, 0, false, true);
                return;
            default:
                if (i == 0) {
                    ov1Var.yd(true);
                    return;
                } else {
                    ov1Var.finishFragment();
                    return;
                }
        }
    }
}
