package defpackage;
public final class px9 implements Runnable {
    public final byte a;
    public final cy9 b;
    public final Exception c;

    public px9(cy9 cy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = cy9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        cy9 cy9Var = this.b;
        switch (b) {
            case 0:
                cy9Var.h(exc);
                return;
            case 1:
                cy9Var.h(exc);
                return;
            case 2:
                cy9Var.h(exc);
                return;
            default:
                cy9Var.h(exc);
                return;
        }
    }
}
