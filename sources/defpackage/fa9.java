package defpackage;
public final class fa9 implements Runnable {
    public final byte a;
    public final pa9 b;

    public fa9(pa9 pa9Var, byte b) {
        this.a = b;
        this.b = pa9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.c();
                return;
            case 1:
                pa9Var.d();
                return;
            case 2:
                pa9Var.g(false);
                return;
            default:
                pa9Var.e();
                return;
        }
    }
}
