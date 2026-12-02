package defpackage;
public final class h22 extends d6 {
    public final byte a;
    public final w22 b;

    public h22(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void b(int i) {
        k22 k22Var;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                k22 k22Var2 = w22Var.H1;
                if (i == -1) {
                    if (!k22Var2.r()) {
                        w22Var.dismiss();
                        return;
                    }
                    return;
                }
                k22Var2.J(i);
                return;
            default:
                bra braVar = w22Var.h2;
                if (i == -100) {
                    braVar.U(w22Var.l2, w22Var.q2);
                    return;
                } else if (i == -101) {
                    w22Var.s2.callOnClick();
                    return;
                } else if (i == -102) {
                    r7 r7Var = w22Var.u2;
                    if (r7Var != null) {
                        r7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    braVar.U(w22Var.o2, w22Var.w2);
                    return;
                } else if (i != -1 && (k22Var = w22Var.j4) != null) {
                    k22Var.J(i);
                    return;
                } else {
                    w22Var.g2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
