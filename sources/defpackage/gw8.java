package defpackage;
public final class gw8 implements Runnable {
    public final byte a;
    public final qw8 b;

    public gw8(qw8 qw8Var, byte b) {
        this.a = b;
        this.b = qw8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qw8 qw8Var = this.b;
        switch (b) {
            case 0:
                qw8Var.b();
                return;
            case 1:
                qw8Var.c();
                return;
            case 2:
                qw8Var.f(false);
                return;
            default:
                qw8Var.d();
                return;
        }
    }
}
