package defpackage;
public final class gc0 extends d6 {
    public final byte a;
    public final rc0 b;

    public gc0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    rc0Var.i0();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    rc0Var.i0();
                }
                if (i == 1) {
                    rc0Var.k0();
                    return;
                }
                return;
        }
    }
}
