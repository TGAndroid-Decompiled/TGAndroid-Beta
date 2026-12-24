package defpackage;
public final class lx0 extends d6 {
    public final byte a;
    public final by0 b;

    public lx0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!by0Var.E.A()) {
                        by0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    by0Var.z0 = true;
                    by0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    by0Var.v();
                    return;
                }
                return;
        }
    }
}
