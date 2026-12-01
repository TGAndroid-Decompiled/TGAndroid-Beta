package defpackage;
public final class sw0 extends d6 {
    public final byte a;
    public final ix0 b;

    public sw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!ix0Var.E.A()) {
                        ix0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    ix0Var.z0 = true;
                    ix0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    ix0Var.v();
                    return;
                }
                return;
        }
    }
}
