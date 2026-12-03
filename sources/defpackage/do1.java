package defpackage;
public final class do1 implements hj7 {
    public final byte a;
    public final bw1 b;

    public do1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && i > 0) {
                    b41.b0(bw1Var).m(a41.r, i, 0, 0, bw1Var.Da).j();
                    return;
                }
                return;
            case 1:
                bw1 bw1Var2 = this.b;
                if (i == 0) {
                    bw1Var2.E6 = false;
                    bw1Var2.W9();
                    return;
                }
                bw1Var2.k(i, 0, false, 0, true, 0);
                return;
            default:
                if (i == 0) {
                    bw1Var.zd(true);
                    return;
                } else {
                    bw1Var.finishFragment();
                    return;
                }
        }
    }
}
