package defpackage;
public final class mf8 implements Runnable {
    public final byte a;
    public final qf8 b;

    public mf8(qf8 qf8Var, byte b) {
        this.a = b;
        this.b = qf8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
            case 0:
                qf8Var.d();
                return;
            default:
                qf8Var.f();
                return;
        }
    }
}
