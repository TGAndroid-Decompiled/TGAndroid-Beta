package defpackage;
public final class tc6 implements Runnable {
    public final byte a;
    public final xc6 b;

    public tc6(xc6 xc6Var, byte b) {
        this.a = b;
        this.b = xc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc6 xc6Var = this.b;
        switch (b) {
            case 0:
                xc6Var.b();
                return;
            case 1:
                xc6Var.v(new m1d(), false);
                return;
            default:
                xc6Var.c();
                return;
        }
    }
}
