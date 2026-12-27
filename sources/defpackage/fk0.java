package defpackage;
public final class fk0 implements Runnable {
    public final byte a;
    public final hk0 b;

    public fk0(hk0 hk0Var, byte b) {
        this.a = b;
        this.b = hk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                hk0Var.a(null, false);
                return;
            default:
                hk0Var.b(true);
                return;
        }
    }
}
