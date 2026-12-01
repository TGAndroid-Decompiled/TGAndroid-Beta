package defpackage;
public final class pt9 implements Runnable {
    public final byte a;
    public final cu9 b;
    public final Exception c;

    public pt9(cu9 cu9Var, Exception exc, byte b) {
        this.a = b;
        this.b = cu9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        cu9 cu9Var = this.b;
        switch (b) {
            case 0:
                cu9Var.h(exc);
                return;
            case 1:
                cu9Var.h(exc);
                return;
            case 2:
                cu9Var.h(exc);
                return;
            default:
                cu9Var.h(exc);
                return;
        }
    }
}
