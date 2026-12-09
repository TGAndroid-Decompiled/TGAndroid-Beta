package defpackage;
public final class lc0 extends d6 {
    public final byte a;
    public final wc0 b;

    public lc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    wc0Var.i0();
                    return;
                }
                return;
            default:
                if (i == -1) {
                    wc0Var.i0();
                }
                if (i == 1) {
                    wc0Var.k0();
                    return;
                }
                return;
        }
    }
}
