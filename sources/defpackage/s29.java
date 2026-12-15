package defpackage;
public final class s29 implements Runnable {
    public final byte a;
    public final c39 b;

    public s29(c39 c39Var, byte b) {
        this.a = b;
        this.b = c39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                c39Var.c();
                return;
            case 1:
                c39Var.d();
                return;
            case 2:
                c39Var.g(false);
                return;
            default:
                c39Var.e();
                return;
        }
    }
}
