package defpackage;
public final class sy8 implements Runnable {
    public final byte a;
    public final cz8 b;

    public sy8(cz8 cz8Var, byte b) {
        this.a = b;
        this.b = cz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz8 cz8Var = this.b;
        switch (b) {
            case 0:
                cz8Var.c();
                return;
            case 1:
                cz8Var.d();
                return;
            case 2:
                cz8Var.g(false);
                return;
            default:
                cz8Var.e();
                return;
        }
    }
}
