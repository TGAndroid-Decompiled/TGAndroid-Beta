package defpackage;
public final class c67 implements Runnable {
    public final byte a;
    public final l67 b;

    public c67(l67 l67Var, byte b) {
        this.a = b;
        this.b = l67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l67 l67Var = this.b;
        switch (b) {
            case 0:
                l67Var.e();
                return;
            case 1:
                l67.k(l67Var.q, true, true);
                return;
            default:
                l67Var.e();
                return;
        }
    }
}
