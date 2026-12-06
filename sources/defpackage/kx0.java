package defpackage;
public final class kx0 extends d6 {
    public final byte a;
    public final ay0 b;

    public kx0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!ay0Var.E.A()) {
                        ay0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    ay0Var.z0 = true;
                    ay0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    ay0Var.v();
                    return;
                }
                return;
        }
    }
}
