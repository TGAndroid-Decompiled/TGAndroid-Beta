package defpackage;
public final class nb0 extends d6 {
    public final byte a;
    public final yb0 b;

    public nb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    yb0Var.i0();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    yb0Var.i0();
                }
                if (i == 1) {
                    yb0Var.k0();
                    return;
                }
                return;
        }
    }
}
