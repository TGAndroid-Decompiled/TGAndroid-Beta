package defpackage;
public final class dc0 extends d6 {
    public final byte a;
    public final oc0 b;

    public dc0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    oc0Var.i0();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    oc0Var.i0();
                }
                if (i == 1) {
                    oc0Var.k0();
                    return;
                }
                return;
        }
    }
}
