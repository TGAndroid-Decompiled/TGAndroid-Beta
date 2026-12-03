package defpackage;
public final class mh9 implements Runnable {
    public final byte a;
    public final yi9 b;

    public mh9(yi9 yi9Var, byte b) {
        this.a = b;
        this.b = yi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                pi9 pi9Var = yi9Var.e;
                if (pi9Var != null) {
                    pi9Var.s(yi9Var.K);
                    return;
                }
                return;
            case 1:
                yi9Var.e.t(oi9.a);
                return;
            case 2:
                yi9Var.e.t(oi9.b);
                return;
            default:
                yi9Var.e.t(oi9.c);
                return;
        }
    }
}
