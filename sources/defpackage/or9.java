package defpackage;
public final class or9 implements Runnable {
    public final byte a;
    public final qr9 b;

    public or9(qr9 qr9Var, byte b) {
        this.a = b;
        this.b = qr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qr9 qr9Var = this.b;
        switch (b) {
            case 0:
                qr9Var.g(false);
                return;
            default:
                nr7.f(qr9Var.c).k(311, new Object[0]);
                return;
        }
    }
}
