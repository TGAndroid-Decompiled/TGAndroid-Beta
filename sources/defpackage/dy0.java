package defpackage;
public final class dy0 extends d6 {
    public final byte a;
    public final ty0 b;

    public dy0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!ty0Var.H.A()) {
                        ty0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    ty0Var.C0 = true;
                    ty0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    ty0Var.v();
                    return;
                }
                return;
        }
    }
}
