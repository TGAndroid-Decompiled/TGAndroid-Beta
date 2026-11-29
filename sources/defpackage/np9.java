package defpackage;
public final class np9 implements Runnable {
    public final byte a;
    public final qp9 b;

    public np9(qp9 qp9Var, byte b) {
        this.a = b;
        this.b = qp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qp9 qp9Var = this.b;
        switch (b) {
            case 0:
                qp9Var.g(false);
                return;
            default:
                op7.f(qp9Var.c).k(311, new Object[0]);
                return;
        }
    }
}
