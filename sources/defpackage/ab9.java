package defpackage;
public final class ab9 implements Runnable {
    public final byte a;
    public final kb9 b;

    public ab9(kb9 kb9Var, byte b) {
        this.a = b;
        this.b = kb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                kb9Var.c();
                return;
            case 1:
                kb9Var.d();
                return;
            case 2:
                kb9Var.g(false);
                return;
            default:
                kb9Var.e();
                return;
        }
    }
}
