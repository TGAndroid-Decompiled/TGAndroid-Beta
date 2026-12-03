package defpackage;
public final class bf implements Runnable {
    public final byte a;
    public final fj7 b;

    public bf(fj7 fj7Var, byte b) {
        this.a = b;
        this.b = fj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fj7 fj7Var = this.b;
        switch (b) {
            case 0:
                fj7Var.i(false);
                return;
            case 1:
                fj7Var.i(false);
                return;
            default:
                fj7Var.i(true);
                return;
        }
    }
}
