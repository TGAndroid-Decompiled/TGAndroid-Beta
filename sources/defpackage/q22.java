package defpackage;
public final class q22 extends d6 {
    public final byte a;
    public final f32 b;

    public q22(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void b(int i) {
        t22 t22Var;
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                t22 t22Var2 = f32Var.H1;
                if (i == -1) {
                    if (!t22Var2.r()) {
                        f32Var.dismiss();
                        return;
                    }
                    return;
                }
                t22Var2.J(i);
                return;
            default:
                xta xtaVar = f32Var.h2;
                if (i == -100) {
                    xtaVar.T(f32Var.l2, f32Var.q2);
                    return;
                } else if (i == -101) {
                    f32Var.s2.callOnClick();
                    return;
                } else if (i == -102) {
                    t7 t7Var = f32Var.u2;
                    if (t7Var != null) {
                        t7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    xtaVar.T(f32Var.o2, f32Var.w2);
                    return;
                } else if (i != -1 && (t22Var = f32Var.j4) != null) {
                    t22Var.J(i);
                    return;
                } else {
                    f32Var.g2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
