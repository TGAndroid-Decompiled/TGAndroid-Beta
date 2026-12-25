package defpackage;
public final class bz0 extends d6 {
    public final byte a;
    public final rz0 b;

    public bz0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!rz0Var.H.A()) {
                        rz0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    rz0Var.C0 = true;
                    rz0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    rz0Var.v();
                    return;
                }
                return;
        }
    }
}
