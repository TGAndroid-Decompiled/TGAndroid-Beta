package defpackage;
public final class t27 implements Runnable {
    public final byte a;
    public final c37 b;

    public t27(c37 c37Var, byte b) {
        this.a = b;
        this.b = c37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c37 c37Var = this.b;
        switch (b) {
            case 0:
                c37Var.e();
                return;
            case 1:
                c37.k(c37Var.q, true, true);
                return;
            default:
                c37Var.e();
                return;
        }
    }
}
