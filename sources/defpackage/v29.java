package defpackage;
public final class v29 implements Runnable {
    public final byte a;
    public final f39 b;

    public v29(f39 f39Var, byte b) {
        this.a = b;
        this.b = f39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f39 f39Var = this.b;
        switch (b) {
            case 0:
                f39Var.c();
                return;
            case 1:
                f39Var.d();
                return;
            case 2:
                f39Var.g(false);
                return;
            default:
                f39Var.e();
                return;
        }
    }
}
