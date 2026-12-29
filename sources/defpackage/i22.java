package defpackage;
public final class i22 extends c6 {
    public final byte a;
    public final w22 b;

    public i22(w22 w22Var, byte b) {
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
                k22 k22Var2 = w22Var.K1;
                if (i == -1) {
                    if (!k22Var2.s()) {
                        w22Var.dismiss();
                        return;
                    }
                    return;
                }
                k22Var2.J(i);
                return;
            default:
                gva gvaVar = w22Var.k2;
                if (i == -100) {
                    gvaVar.U(w22Var.o2, w22Var.t2);
                    return;
                } else if (i == -101) {
                    w22Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    r7 r7Var = w22Var.x2;
                    if (r7Var != null) {
                        r7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    gvaVar.U(w22Var.r2, w22Var.z2);
                    return;
                } else if (i != -1 && (k22Var = w22Var.m4) != null) {
                    k22Var.J(i);
                    return;
                } else {
                    w22Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
