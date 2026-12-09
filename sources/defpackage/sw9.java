package defpackage;
public final class sw9 implements Runnable {
    public final byte a;
    public final fx9 b;
    public final Exception c;

    public sw9(fx9 fx9Var, Exception exc, byte b) {
        this.a = b;
        this.b = fx9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                fx9Var.h(exc);
                return;
            case 1:
                fx9Var.h(exc);
                return;
            case 2:
                fx9Var.h(exc);
                return;
            default:
                fx9Var.h(exc);
                return;
        }
    }
}
