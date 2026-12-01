package defpackage;
public final class pr9 implements Runnable {
    public final byte a;
    public final rr9 b;

    public pr9(rr9 rr9Var, byte b) {
        this.a = b;
        this.b = rr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rr9 rr9Var = this.b;
        switch (b) {
            case 0:
                rr9Var.g(false);
                return;
            default:
                or7.f(rr9Var.c).k(311, new Object[0]);
                return;
        }
    }
}
