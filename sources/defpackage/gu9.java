package defpackage;
public final class gu9 implements Runnable {
    public final byte a;
    public final tu9 b;
    public final Exception c;

    public gu9(tu9 tu9Var, Exception exc, byte b) {
        this.a = b;
        this.b = tu9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                tu9Var.h(exc);
                return;
            case 1:
                tu9Var.h(exc);
                return;
            case 2:
                tu9Var.h(exc);
                return;
            default:
                tu9Var.h(exc);
                return;
        }
    }
}
