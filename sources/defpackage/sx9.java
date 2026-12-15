package defpackage;
public final class sx9 implements Runnable {
    public final byte a;
    public final o89 b;
    public final Exception c;

    public sx9(o89 o89Var, Exception exc, byte b) {
        this.a = b;
        this.b = o89Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        o89 o89Var = this.b;
        switch (b) {
            case 0:
                ((cy9) o89Var.b).h(exc);
                return;
            default:
                cy9 cy9Var = (cy9) o89Var.b;
                cy9Var.m.a("recording segment interrupted in state=".concat(ms9.A(cy9Var.b0)), exc);
                int i = cy9Var.b0;
                if (i == 3) {
                    cy9Var.q();
                    return;
                } else if (i == 2) {
                    cy9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
