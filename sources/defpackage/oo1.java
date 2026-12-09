package defpackage;
public final class oo1 implements fl7 {
    public final byte a;
    public final kw1 b;

    public oo1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                if (kw1Var.getParentActivity() != null && kw1Var.fragmentView != null && i > 0) {
                    m41.b0(kw1Var).m(l41.r, i, 0, 0, kw1Var.Da).j();
                    return;
                }
                return;
            case 1:
                kw1 kw1Var2 = this.b;
                if (i == 0) {
                    kw1Var2.E6 = false;
                    kw1Var2.W9();
                    return;
                }
                kw1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    kw1Var.Bd(true);
                    return;
                } else {
                    kw1Var.finishFragment();
                    return;
                }
        }
    }
}
