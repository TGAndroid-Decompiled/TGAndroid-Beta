package defpackage;
public final class pf implements Runnable {
    public final byte a;
    public final rl7 b;

    public pf(rl7 rl7Var, byte b) {
        this.a = b;
        this.b = rl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rl7 rl7Var = this.b;
        switch (b) {
            case 0:
                rl7Var.n(false);
                return;
            case 1:
                rl7Var.n(false);
                return;
            default:
                rl7Var.n(true);
                return;
        }
    }
}
