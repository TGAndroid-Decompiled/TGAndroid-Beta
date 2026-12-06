package defpackage;
public final class k57 implements Runnable {
    public final byte a;
    public final t57 b;

    public k57(t57 t57Var, byte b) {
        this.a = b;
        this.b = t57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t57 t57Var = this.b;
        switch (b) {
            case 0:
                t57Var.e();
                return;
            case 1:
                t57.k(t57Var.q, true, true);
                return;
            default:
                t57Var.e();
                return;
        }
    }
}
