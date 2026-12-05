package defpackage;
public final class lv9 implements Runnable {
    public final byte a;
    public final yv9 b;
    public final Exception c;

    public lv9(yv9 yv9Var, Exception exc, byte b) {
        this.a = b;
        this.b = yv9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.h(exc);
                return;
            case 1:
                yv9Var.h(exc);
                return;
            case 2:
                yv9Var.h(exc);
                return;
            default:
                yv9Var.h(exc);
                return;
        }
    }
}
