package defpackage;
public final class a47 implements Runnable {
    public final byte a;
    public final j47 b;

    public a47(j47 j47Var, byte b) {
        this.a = b;
        this.b = j47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j47 j47Var = this.b;
        switch (b) {
            case 0:
                j47Var.e();
                return;
            case 1:
                j47.k(j47Var.q, true, true);
                return;
            default:
                j47Var.e();
                return;
        }
    }
}
