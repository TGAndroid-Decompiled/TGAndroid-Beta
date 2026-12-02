package defpackage;
public final class ex0 extends d6 {
    public final byte a;
    public final ux0 b;

    public ex0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!ux0Var.E.A()) {
                        ux0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    ux0Var.z0 = true;
                    ux0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    ux0Var.v();
                    return;
                }
                return;
        }
    }
}
