package defpackage;
public final class of implements Runnable {
    public final byte a;
    public final qk7 b;

    public of(qk7 qk7Var, byte b) {
        this.a = b;
        this.b = qk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qk7 qk7Var = this.b;
        switch (b) {
            case 0:
                qk7Var.f(false);
                return;
            case 1:
                qk7Var.f(false);
                return;
            default:
                qk7Var.f(true);
                return;
        }
    }
}
