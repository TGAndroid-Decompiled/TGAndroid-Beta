package defpackage;
public final class lq9 implements Runnable {
    public final byte a;
    public final nq9 b;

    public lq9(nq9 nq9Var, byte b) {
        this.a = b;
        this.b = nq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nq9 nq9Var = this.b;
        switch (b) {
            case 0:
                nq9Var.g(false);
                return;
            default:
                lq7.f(nq9Var.c).k(311, new Object[0]);
                return;
        }
    }
}
