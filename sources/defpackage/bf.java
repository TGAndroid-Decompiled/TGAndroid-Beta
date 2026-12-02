package defpackage;
public final class bf implements Runnable {
    public final byte a;
    public final gj7 b;

    public bf(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.i(false);
                return;
            case 1:
                gj7Var.i(false);
                return;
            default:
                gj7Var.i(true);
                return;
        }
    }
}
