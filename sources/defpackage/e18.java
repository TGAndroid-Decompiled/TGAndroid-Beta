package defpackage;
public final class e18 implements Runnable {
    public final byte a;
    public final g18 b;
    public final Throwable c;

    public e18(g18 g18Var, Throwable th, byte b) {
        this.a = b;
        this.b = g18Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                g18Var.e = "failed: " + th.getMessage();
                return;
            default:
                g18Var.e = "benchmark failed: " + th.getMessage();
                return;
        }
    }
}
