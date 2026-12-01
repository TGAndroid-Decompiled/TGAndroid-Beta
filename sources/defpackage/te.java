package defpackage;
public final class te implements Runnable {
    public final byte a;
    public final ni7 b;

    public te(ni7 ni7Var, byte b) {
        this.a = b;
        this.b = ni7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni7 ni7Var = this.b;
        switch (b) {
            case 0:
                ni7Var.i(false);
                return;
            case 1:
                ni7Var.i(false);
                return;
            default:
                ni7Var.i(true);
                return;
        }
    }
}
