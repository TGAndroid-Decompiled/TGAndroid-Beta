package defpackage;
public final class ov9 implements Runnable {
    public final byte a;
    public final qv9 b;

    public ov9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                qv9Var.g(false);
                return;
            default:
                ov7.f(qv9Var.c).k(313, new Object[0]);
                return;
        }
    }
}
