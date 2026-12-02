package defpackage;
public final class t47 implements Runnable {
    public final byte a;
    public final c57 b;

    public t47(c57 c57Var, byte b) {
        this.a = b;
        this.b = c57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.e();
                return;
            case 1:
                c57.k(c57Var.q, true, true);
                return;
            default:
                c57Var.e();
                return;
        }
    }
}
