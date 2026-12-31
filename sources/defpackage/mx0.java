package defpackage;
public final class mx0 extends e6 {
    public final byte a;
    public final cy0 b;

    public mx0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!cy0Var.H.A()) {
                        cy0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    cy0Var.C0 = true;
                    cy0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    cy0Var.v();
                    return;
                }
                return;
        }
    }
}
