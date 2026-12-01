package defpackage;
public final class te implements Runnable {
    public final byte a;
    public final mi7 b;

    public te(mi7 mi7Var, byte b) {
        this.a = b;
        this.b = mi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi7 mi7Var = this.b;
        switch (b) {
            case 0:
                mi7Var.i(false);
                return;
            case 1:
                mi7Var.i(false);
                return;
            default:
                mi7Var.i(true);
                return;
        }
    }
}
