package defpackage;
public final class en1 implements oh7 {
    public final byte a;
    public final cv1 b;

    public en1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && i > 0) {
                    e31.b0(cv1Var).m(d31.r, i, 0, 0, cv1Var.Da).j();
                    return;
                }
                return;
            case 1:
                cv1 cv1Var2 = this.b;
                if (i == 0) {
                    cv1Var2.E6 = false;
                    cv1Var2.V9();
                    return;
                }
                cv1Var2.I(i, 0, 0, 0, false, true);
                return;
            default:
                if (i == 0) {
                    cv1Var.yd(true);
                    return;
                } else {
                    cv1Var.finishFragment();
                    return;
                }
        }
    }
}
