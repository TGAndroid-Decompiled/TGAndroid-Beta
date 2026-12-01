package defpackage;
public final class u12 extends d6 {
    public final byte a;
    public final j22 b;

    public u12(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override
    public final void b(int i) {
        x12 x12Var;
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                x12 x12Var2 = j22Var.H1;
                if (i == -1) {
                    if (!x12Var2.r()) {
                        j22Var.dismiss();
                        return;
                    }
                    return;
                }
                x12Var2.J(i);
                return;
            default:
                hqa hqaVar = j22Var.h2;
                if (i == -100) {
                    hqaVar.U(j22Var.l2, j22Var.q2);
                    return;
                } else if (i == -101) {
                    j22Var.s2.callOnClick();
                    return;
                } else if (i == -102) {
                    r7 r7Var = j22Var.u2;
                    if (r7Var != null) {
                        r7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    hqaVar.U(j22Var.o2, j22Var.w2);
                    return;
                } else if (i != -1 && (x12Var = j22Var.j4) != null) {
                    x12Var.J(i);
                    return;
                } else {
                    j22Var.g2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
