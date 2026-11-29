package defpackage;
public final class vf implements Runnable {
    public final byte a;
    public final fh7 b;

    public vf(fh7 fh7Var, byte b) {
        this.a = b;
        this.b = fh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fh7 fh7Var = this.b;
        switch (b) {
            case 0:
                fh7Var.A(false);
                return;
            case 1:
                fh7Var.A(false);
                return;
            default:
                fh7Var.A(true);
                return;
        }
    }
}
