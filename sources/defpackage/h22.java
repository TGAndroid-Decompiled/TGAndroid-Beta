package defpackage;
public final class h22 extends c6 {
    public final byte a;
    public final v22 b;

    public h22(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override
    public final void b(int i) {
        j22 j22Var;
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                j22 j22Var2 = v22Var.K1;
                if (i == -1) {
                    if (!j22Var2.s()) {
                        v22Var.dismiss();
                        return;
                    }
                    return;
                }
                j22Var2.J(i);
                return;
            default:
                mta mtaVar = v22Var.k2;
                if (i == -100) {
                    mtaVar.U(v22Var.o2, v22Var.t2);
                    return;
                } else if (i == -101) {
                    v22Var.v2.callOnClick();
                    return;
                } else if (i == -102) {
                    r7 r7Var = v22Var.x2;
                    if (r7Var != null) {
                        r7Var.callOnClick();
                        return;
                    }
                    return;
                } else if (i == -103) {
                    mtaVar.U(v22Var.r2, v22Var.z2);
                    return;
                } else if (i != -1 && (j22Var = v22Var.m4) != null) {
                    j22Var.J(i);
                    return;
                } else {
                    v22Var.j2.getActionBarMenuOnItemClick().b(i);
                    return;
                }
        }
    }
}
