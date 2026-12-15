package defpackage;
public final class pf implements Runnable {
    public final byte a;
    public final ql7 b;

    public pf(ql7 ql7Var, byte b) {
        this.a = b;
        this.b = ql7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql7 ql7Var = this.b;
        switch (b) {
            case 0:
                ql7Var.n(false);
                return;
            case 1:
                ql7Var.n(false);
                return;
            default:
                ql7Var.n(true);
                return;
        }
    }
}
