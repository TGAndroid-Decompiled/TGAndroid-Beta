package defpackage;
public final class n49 implements Runnable {
    public final byte a;
    public final x49 b;

    public n49(x49 x49Var, byte b) {
        this.a = b;
        this.b = x49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                x49Var.c();
                return;
            case 1:
                x49Var.d();
                return;
            case 2:
                x49Var.g(false);
                return;
            default:
                x49Var.e();
                return;
        }
    }
}
