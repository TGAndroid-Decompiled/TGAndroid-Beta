package defpackage;
public final class q99 implements Runnable {
    public final byte a;
    public final aa9 b;

    public q99(aa9 aa9Var, byte b) {
        this.a = b;
        this.b = aa9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aa9 aa9Var = this.b;
        switch (b) {
            case 0:
                aa9Var.c();
                return;
            case 1:
                aa9Var.d();
                return;
            case 2:
                aa9Var.g(false);
                return;
            default:
                aa9Var.e();
                return;
        }
    }
}
