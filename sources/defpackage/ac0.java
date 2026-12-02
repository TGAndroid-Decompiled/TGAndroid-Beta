package defpackage;
public final class ac0 extends d6 {
    public final byte a;
    public final lc0 b;

    public ac0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    lc0Var.i0();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    lc0Var.i0();
                }
                if (i == 1) {
                    lc0Var.k0();
                    return;
                }
                return;
        }
    }
}
