package defpackage;
public final class iu9 implements Runnable {
    public final byte a;
    public final xc9 b;
    public final Exception c;

    public iu9(xc9 xc9Var, Exception exc, byte b) {
        this.a = b;
        this.b = xc9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                ((su9) xc9Var.b).h(exc);
                return;
            default:
                su9 su9Var = (su9) xc9Var.b;
                su9Var.m.a("recording segment interrupted in state=".concat(cn9.A(su9Var.b0)), exc);
                int i = su9Var.b0;
                if (i == 3) {
                    su9Var.q();
                    return;
                } else if (i == 2) {
                    su9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
