package defpackage;
public final class es9 implements Runnable {
    public final byte a;
    public final gs9 b;

    public es9(gs9 gs9Var, byte b) {
        this.a = b;
        this.b = gs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gs9 gs9Var = this.b;
        switch (b) {
            case 0:
                gs9Var.g(false);
                return;
            default:
                ds7.f(gs9Var.c).k(311, new Object[0]);
                return;
        }
    }
}
