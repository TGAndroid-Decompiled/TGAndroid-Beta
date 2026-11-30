package defpackage;
public final class b37 implements Runnable {
    public final byte a;
    public final k37 b;

    public b37(k37 k37Var, byte b) {
        this.a = b;
        this.b = k37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k37 k37Var = this.b;
        switch (b) {
            case 0:
                k37Var.e();
                return;
            case 1:
                k37.k(k37Var.q, true, true);
                return;
            default:
                k37Var.e();
                return;
        }
    }
}
