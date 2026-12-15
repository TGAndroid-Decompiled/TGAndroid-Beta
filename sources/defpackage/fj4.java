package defpackage;
public final class fj4 implements Runnable {
    public final byte a;
    public final hj4 b;

    public fj4(hj4 hj4Var, byte b) {
        this.a = b;
        this.b = hj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hj4 hj4Var = this.b;
        switch (b) {
            case 0:
                hj4Var.d();
                return;
            case 1:
                hj4Var.a();
                return;
            default:
                hj4Var.b(hj4Var.E);
                return;
        }
    }
}
