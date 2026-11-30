package defpackage;
public final class ns9 implements Runnable {
    public final byte a;
    public final at9 b;
    public final Exception c;

    public ns9(at9 at9Var, Exception exc, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                at9Var.h(exc);
                return;
            case 1:
                at9Var.h(exc);
                return;
            case 2:
                at9Var.h(exc);
                return;
            default:
                at9Var.h(exc);
                return;
        }
    }
}
