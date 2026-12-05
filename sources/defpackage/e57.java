package defpackage;
public final class e57 implements Runnable {
    public final byte a;
    public final n57 b;

    public e57(n57 n57Var, byte b) {
        this.a = b;
        this.b = n57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.b;
        switch (b) {
            case 0:
                n57Var.e();
                return;
            case 1:
                n57.k(n57Var.q, true, true);
                return;
            default:
                n57Var.e();
                return;
        }
    }
}
