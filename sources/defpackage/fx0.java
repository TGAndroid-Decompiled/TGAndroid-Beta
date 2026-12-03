package defpackage;
public final class fx0 extends d6 {
    public final byte a;
    public final vx0 b;

    public fx0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!vx0Var.E.A()) {
                        vx0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    vx0Var.z0 = true;
                    vx0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    vx0Var.v();
                    return;
                }
                return;
        }
    }
}
