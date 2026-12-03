package defpackage;
public final class u47 implements Runnable {
    public final byte a;
    public final d57 b;

    public u47(d57 d57Var, byte b) {
        this.a = b;
        this.b = d57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d57 d57Var = this.b;
        switch (b) {
            case 0:
                d57Var.e();
                return;
            case 1:
                d57.k(d57Var.q, true, true);
                return;
            default:
                d57Var.e();
                return;
        }
    }
}
