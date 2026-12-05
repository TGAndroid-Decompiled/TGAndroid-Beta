package defpackage;
public final class cf implements Runnable {
    public final byte a;
    public final rj7 b;

    public cf(rj7 rj7Var, byte b) {
        this.a = b;
        this.b = rj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rj7 rj7Var = this.b;
        switch (b) {
            case 0:
                rj7Var.g(false);
                return;
            case 1:
                rj7Var.g(false);
                return;
            default:
                rj7Var.g(true);
                return;
        }
    }
}
