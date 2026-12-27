package defpackage;
public final class e42 extends d6 {
    public final byte a;
    public final t42 b;

    public e42(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override
    public final void b(int i) {
        h42 h42Var;
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                h42 h42Var2 = t42Var.K1;
                if (i == -1) {
                    if (!h42Var2.s()) {
                        t42Var.dismiss();
                        return;
                    }
                    return;
                }
                h42Var2.I(i);
                return;
            default:
                n4b n4bVar = t42Var.k2;
                if (i == -100) {
                    n4bVar.U(t42Var.o2, t42Var.t2);
                    return;
                } else if (i == -101) {
                    t42Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = t42Var.x2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    n4bVar.U(t42Var.r2, t42Var.z2);
                    return;
                } else if (i != -1 && (h42Var = t42Var.m4) != null) {
                    h42Var.I(i);
                    return;
                } else {
                    t42Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
