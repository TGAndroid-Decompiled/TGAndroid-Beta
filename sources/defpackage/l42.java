package defpackage;
public final class l42 extends d6 {
    public final byte a;
    public final a52 b;

    public l42(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override
    public final void b(int i) {
        o42 o42Var;
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                o42 o42Var2 = a52Var.K1;
                if (i == -1) {
                    if (!o42Var2.s()) {
                        a52Var.dismiss();
                        return;
                    }
                    return;
                }
                o42Var2.J(i);
                return;
            default:
                v4b v4bVar = a52Var.k2;
                if (i == -100) {
                    v4bVar.T(a52Var.o2, a52Var.t2);
                    return;
                } else if (i == -101) {
                    a52Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = a52Var.x2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    v4bVar.T(a52Var.r2, a52Var.z2);
                    return;
                } else if (i != -1 && (o42Var = a52Var.m4) != null) {
                    o42Var.J(i);
                    return;
                } else {
                    a52Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
