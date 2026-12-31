package defpackage;
public final class nq9 implements Runnable {
    public final byte a;
    public final pq9 b;

    public nq9(pq9 pq9Var, byte b) {
        this.a = b;
        this.b = pq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq9 pq9Var = this.b;
        switch (b) {
            case 0:
                pq9Var.g(false);
                return;
            default:
                ws7.f(pq9Var.c).k(317, new Object[0]);
                return;
        }
    }
}
