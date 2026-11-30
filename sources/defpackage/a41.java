package defpackage;
public final class a41 implements Runnable {
    public final byte a;
    public final h41 b;

    public a41(h41 h41Var, byte b) {
        this.a = b;
        this.b = h41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h41 h41Var = this.b;
        switch (b) {
            case 0:
                h41Var.i0();
                return;
            case 1:
                h41Var.m0();
                return;
            default:
                a41 a41Var = h41Var.e;
                hl.r(a41Var);
                hl.e3(a41Var, 5000L);
                return;
        }
    }
}
