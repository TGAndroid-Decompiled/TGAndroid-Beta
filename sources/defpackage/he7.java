package defpackage;
public final class he7 implements Runnable {
    public final byte a;
    public final qe7 b;

    public he7(qe7 qe7Var, byte b) {
        this.a = b;
        this.b = qe7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qe7 qe7Var = this.b;
        switch (b) {
            case 0:
                qe7Var.e();
                return;
            case 1:
                qe7.k(qe7Var.q, true, true);
                return;
            default:
                qe7Var.e();
                return;
        }
    }
}
