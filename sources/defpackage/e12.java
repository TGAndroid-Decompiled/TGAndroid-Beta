package defpackage;
public final class e12 extends e6 {
    public final byte a;
    public final s12 b;

    public e12(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void b(int i) {
        g12 g12Var;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                g12 g12Var2 = s12Var.K1;
                if (i == -1) {
                    if (!g12Var2.s()) {
                        s12Var.dismiss();
                        return;
                    }
                    return;
                }
                g12Var2.I(i);
                return;
            default:
                poa poaVar = s12Var.k2;
                if (i == -100) {
                    poaVar.U(s12Var.o2, s12Var.t2);
                    return;
                } else if (i == -101) {
                    s12Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = s12Var.x2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    poaVar.U(s12Var.r2, s12Var.z2);
                    return;
                } else if (i != -1 && (g12Var = s12Var.m4) != null) {
                    g12Var.I(i);
                    return;
                } else {
                    s12Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
