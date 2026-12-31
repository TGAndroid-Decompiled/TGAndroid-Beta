package defpackage;
public final class l28 implements Runnable {
    public final byte a;
    public final g38 b;
    public final wt9 c;

    public l28(g38 g38Var, wt9 wt9Var, byte b) {
        this.a = b;
        this.b = g38Var;
        this.c = wt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wt9 wt9Var = this.c;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.x0(wt9Var, true);
                return;
            default:
                g38Var.v0(wt9Var);
                return;
        }
    }
}
