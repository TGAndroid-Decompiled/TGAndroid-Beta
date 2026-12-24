package defpackage;
public final class f22 extends d6 {
    public final byte a;
    public final u22 b;

    public f22(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override
    public final void b(int i) {
        i22 i22Var;
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                i22 i22Var2 = u22Var.H1;
                if (i == -1) {
                    if (!i22Var2.s()) {
                        u22Var.dismiss();
                        return;
                    }
                    return;
                }
                i22Var2.J(i);
                return;
            default:
                dxa dxaVar = u22Var.h2;
                if (i == -100) {
                    dxaVar.S(u22Var.l2, u22Var.q2);
                    return;
                } else if (i == -101) {
                    u22Var.s2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = u22Var.u2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    dxaVar.S(u22Var.o2, u22Var.w2);
                    return;
                } else if (i != -1 && (i22Var = u22Var.j4) != null) {
                    i22Var.J(i);
                    return;
                } else {
                    u22Var.g2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
