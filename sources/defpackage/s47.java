package defpackage;
public final class s47 implements Runnable {
    public final byte a;
    public final b57 b;

    public s47(b57 b57Var, byte b) {
        this.a = b;
        this.b = b57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b57 b57Var = this.b;
        switch (b) {
            case 0:
                b57Var.e();
                return;
            case 1:
                b57.k(b57Var.q, true, true);
                return;
            default:
                b57Var.e();
                return;
        }
    }
}
