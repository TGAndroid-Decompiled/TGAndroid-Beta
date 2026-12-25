package defpackage;
public final class j42 extends d6 {
    public final byte a;
    public final y42 b;

    public j42(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override
    public final void b(int i) {
        m42 m42Var;
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                m42 m42Var2 = y42Var.K1;
                if (i == -1) {
                    if (!m42Var2.s()) {
                        y42Var.dismiss();
                        return;
                    }
                    return;
                }
                m42Var2.J(i);
                return;
            default:
                v3b v3bVar = y42Var.k2;
                if (i == -100) {
                    v3bVar.U(y42Var.o2, y42Var.t2);
                    return;
                } else if (i == -101) {
                    y42Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = y42Var.x2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    v3bVar.U(y42Var.r2, y42Var.z2);
                    return;
                } else if (i != -1 && (m42Var = y42Var.m4) != null) {
                    m42Var.J(i);
                    return;
                } else {
                    y42Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
