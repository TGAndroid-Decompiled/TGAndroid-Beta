package defpackage;
public final class lw9 implements Runnable {
    public final byte a;
    public final uj9 b;
    public final Exception c;

    public lw9(uj9 uj9Var, Exception exc, byte b) {
        this.a = b;
        this.b = uj9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        uj9 uj9Var = this.b;
        switch (b) {
            case 0:
                ((ww9) uj9Var.b).h(exc);
                return;
            default:
                ww9 ww9Var = (ww9) uj9Var.b;
                ww9Var.m.a("recording segment interrupted in state=".concat(gp9.A(ww9Var.b0)), exc);
                int i = ww9Var.b0;
                if (i == 3) {
                    ww9Var.q();
                    return;
                } else if (i == 2) {
                    ww9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
