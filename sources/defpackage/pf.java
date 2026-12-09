package defpackage;
public final class pf implements Runnable {
    public final byte a;
    public final dl7 b;

    public pf(dl7 dl7Var, byte b) {
        this.a = b;
        this.b = dl7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dl7 dl7Var = this.b;
        switch (b) {
            case 0:
                dl7Var.g(false);
                return;
            case 1:
                dl7Var.g(false);
                return;
            default:
                dl7Var.g(true);
                return;
        }
    }
}
