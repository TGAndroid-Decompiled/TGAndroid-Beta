package defpackage;
public final class mw9 implements Runnable {
    public final byte a;
    public final ow9 b;

    public mw9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.g(false);
                return;
            default:
                ex7.f(ow9Var.c).k(317, new Object[0]);
                return;
        }
    }
}
