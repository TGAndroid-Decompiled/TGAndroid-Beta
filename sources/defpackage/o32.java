package defpackage;
public final class o32 extends d6 {
    public final byte a;
    public final d42 b;

    public o32(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void b(int i) {
        r32 r32Var;
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                r32 r32Var2 = d42Var.K1;
                if (i == -1) {
                    if (!r32Var2.s()) {
                        d42Var.dismiss();
                        return;
                    }
                    return;
                }
                r32Var2.I(i);
                return;
            default:
                z2b z2bVar = d42Var.k2;
                if (i == -100) {
                    z2bVar.S(d42Var.o2, d42Var.t2);
                    return;
                } else if (i == -101) {
                    d42Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = d42Var.x2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    z2bVar.S(d42Var.r2, d42Var.z2);
                    return;
                } else if (i != -1 && (r32Var = d42Var.m4) != null) {
                    r32Var.I(i);
                    return;
                } else {
                    d42Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
