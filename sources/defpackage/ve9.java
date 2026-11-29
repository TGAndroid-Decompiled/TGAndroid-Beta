package defpackage;
public final class ve9 implements Runnable {
    public final byte a;
    public final hg9 b;

    public ve9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = hg9Var.e;
                if (yf9Var != null) {
                    yf9Var.s(hg9Var.K);
                    return;
                }
                return;
            case 1:
                hg9Var.e.t(xf9.a);
                return;
            case 2:
                hg9Var.e.t(xf9.b);
                return;
            default:
                hg9Var.e.t(xf9.c);
                return;
        }
    }
}
