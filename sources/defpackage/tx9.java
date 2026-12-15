package defpackage;
public final class tx9 implements Runnable {
    public final byte a;
    public final gy9 b;
    public final Exception c;

    public tx9(gy9 gy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = gy9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        gy9 gy9Var = this.b;
        switch (b) {
            case 0:
                gy9Var.h(exc);
                return;
            case 1:
                gy9Var.h(exc);
                return;
            case 2:
                gy9Var.h(exc);
                return;
            default:
                gy9Var.h(exc);
                return;
        }
    }
}
