package defpackage;
public final class i87 implements Runnable {
    public final byte a;
    public final q87 b;

    public i87(q87 q87Var, byte b) {
        this.a = b;
        this.b = q87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q87 q87Var = this.b;
        switch (b) {
            case 0:
                q87Var.e();
                return;
            case 1:
                q87.k(q87Var.q, true, true);
                return;
            default:
                q87Var.e();
                return;
        }
    }
}
