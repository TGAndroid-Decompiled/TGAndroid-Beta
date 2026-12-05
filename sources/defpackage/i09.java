package defpackage;
public final class i09 implements Runnable {
    public final byte a;
    public final s09 b;

    public i09(s09 s09Var, byte b) {
        this.a = b;
        this.b = s09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s09 s09Var = this.b;
        switch (b) {
            case 0:
                s09Var.c();
                return;
            case 1:
                s09Var.d();
                return;
            case 2:
                s09Var.g(false);
                return;
            default:
                s09Var.e();
                return;
        }
    }
}
