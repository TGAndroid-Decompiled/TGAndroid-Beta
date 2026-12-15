package defpackage;
public final class sx9 implements Runnable {
    public final byte a;
    public final fy9 b;
    public final Exception c;

    public sx9(fy9 fy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = fy9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fy9 fy9Var = this.b;
        switch (b) {
            case 0:
                fy9Var.h(exc);
                return;
            case 1:
                fy9Var.h(exc);
                return;
            case 2:
                fy9Var.h(exc);
                return;
            default:
                fy9Var.h(exc);
                return;
        }
    }
}
