package defpackage;
public final class pf implements Runnable {
    public final byte a;
    public final tl7 b;

    public pf(tl7 tl7Var, byte b) {
        this.a = b;
        this.b = tl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl7 tl7Var = this.b;
        switch (b) {
            case 0:
                tl7Var.n(false);
                return;
            case 1:
                tl7Var.n(false);
                return;
            default:
                tl7Var.n(true);
                return;
        }
    }
}
