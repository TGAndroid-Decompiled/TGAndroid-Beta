package defpackage;
public final class g92 implements Runnable {
    public final byte a;
    public final lw3 b;

    public g92(lw3 lw3Var, byte b) {
        this.a = b;
        this.b = lw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lw3 lw3Var = this.b;
        switch (b) {
            case 0:
                kw3 kw3Var = lw3Var.d;
                kw3Var.requestFocus();
                bm.H3(kw3Var);
                return;
            default:
                bm.w1(lw3Var.d);
                return;
        }
    }
}
