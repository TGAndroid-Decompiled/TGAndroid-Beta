package defpackage;
public final class g87 implements Runnable {
    public final byte a;
    public final p87 b;

    public g87(p87 p87Var, byte b) {
        this.a = b;
        this.b = p87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p87 p87Var = this.b;
        switch (b) {
            case 0:
                p87Var.e();
                return;
            case 1:
                p87.k(p87Var.q, true, true);
                return;
            default:
                p87Var.e();
                return;
        }
    }
}
