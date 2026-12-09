package defpackage;
public final class px0 extends d6 {
    public final byte a;
    public final fy0 b;

    public px0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!fy0Var.E.A()) {
                        fy0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    fy0Var.z0 = true;
                    fy0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    fy0Var.v();
                    return;
                }
                return;
        }
    }
}
