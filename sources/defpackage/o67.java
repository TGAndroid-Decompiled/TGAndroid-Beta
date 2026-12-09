package defpackage;
public final class o67 implements Runnable {
    public final byte a;
    public final x67 b;

    public o67(x67 x67Var, byte b) {
        this.a = b;
        this.b = x67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x67 x67Var = this.b;
        switch (b) {
            case 0:
                x67Var.e();
                return;
            case 1:
                x67.k(x67Var.q, true, true);
                return;
            default:
                x67Var.e();
                return;
        }
    }
}
