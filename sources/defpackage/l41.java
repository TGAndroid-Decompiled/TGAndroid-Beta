package defpackage;
public final class l41 implements Runnable {
    public final byte a;
    public final s41 b;

    public l41(s41 s41Var, byte b) {
        this.a = b;
        this.b = s41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s41 s41Var = this.b;
        switch (b) {
            case 0:
                s41Var.i0();
                return;
            case 1:
                s41Var.m0();
                return;
            default:
                l41 l41Var = s41Var.e;
                gl.r(l41Var);
                gl.e3(l41Var, 5000L);
                return;
        }
    }
}
