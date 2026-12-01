package defpackage;
public final class dh4 implements Runnable {
    public final byte a;
    public final fh4 b;

    public dh4(fh4 fh4Var, byte b) {
        this.a = b;
        this.b = fh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fh4 fh4Var = this.b;
        switch (b) {
            case 0:
                fh4Var.d();
                return;
            case 1:
                fh4Var.a();
                return;
            default:
                fh4Var.b(fh4Var.E);
                return;
        }
    }
}
