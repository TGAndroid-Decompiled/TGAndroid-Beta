package defpackage;
public final class i22 extends d6 {
    public final byte a;
    public final x22 b;

    public i22(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override
    public final void b(int i) {
        l22 l22Var;
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                l22 l22Var2 = x22Var.H1;
                if (i == -1) {
                    if (!l22Var2.r()) {
                        x22Var.dismiss();
                        return;
                    }
                    return;
                }
                l22Var2.J(i);
                return;
            default:
                bra braVar = x22Var.h2;
                if (i == -100) {
                    braVar.T(x22Var.l2, x22Var.q2);
                    return;
                } else if (i == -101) {
                    x22Var.s2.callOnClick();
                    return;
                } else if (i == -102) {
                    r7 r7Var = x22Var.u2;
                    if (r7Var != null) {
                        r7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    braVar.T(x22Var.o2, x22Var.w2);
                    return;
                } else if (i != -1 && (l22Var = x22Var.j4) != null) {
                    l22Var.J(i);
                    return;
                } else {
                    x22Var.g2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
