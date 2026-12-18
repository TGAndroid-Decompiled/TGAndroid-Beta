package defpackage;
public final class mx2 implements Runnable {
    public final byte a;
    public final yx2 b;

    public mx2(yx2 yx2Var, byte b) {
        this.a = b;
        this.b = yx2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                yx2Var.l0();
                return;
            case 1:
                if (yx2Var.N) {
                    yx2Var.d.d.requestFocus();
                    cm.H3(yx2Var.d.d);
                    return;
                }
                return;
            default:
                yx2Var.presentFragment(zw1.ka(yx2Var.L), true);
                return;
        }
    }
}
