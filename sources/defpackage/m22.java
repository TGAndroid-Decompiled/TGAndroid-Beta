package defpackage;
public final class m22 extends d6 {
    public final byte a;
    public final b32 b;

    public m22(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void b(int i) {
        p22 p22Var;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                p22 p22Var2 = b32Var.H1;
                if (i == -1) {
                    if (!p22Var2.s()) {
                        b32Var.dismiss();
                        return;
                    }
                    return;
                }
                p22Var2.I(i);
                return;
            default:
                ata ataVar = b32Var.h2;
                if (i == -100) {
                    ataVar.T(b32Var.l2, b32Var.q2);
                    return;
                } else if (i == -101) {
                    b32Var.s2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = b32Var.u2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    ataVar.T(b32Var.o2, b32Var.w2);
                    return;
                } else if (i != -1 && (p22Var = b32Var.j4) != null) {
                    p22Var.I(i);
                    return;
                } else {
                    b32Var.g2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
