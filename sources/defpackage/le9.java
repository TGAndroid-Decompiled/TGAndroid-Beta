package defpackage;
public final class le9 implements Runnable {
    public final byte a;
    public final xf9 b;

    public le9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                of9 of9Var = xf9Var.e;
                if (of9Var != null) {
                    of9Var.s(xf9Var.K);
                    return;
                }
                return;
            case 1:
                xf9Var.e.t(nf9.a);
                return;
            case 2:
                xf9Var.e.t(nf9.b);
                return;
            default:
                xf9Var.e.t(nf9.c);
                return;
        }
    }
}
