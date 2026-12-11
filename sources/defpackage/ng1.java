package defpackage;
public final class ng1 implements Runnable {
    public final byte a;
    public final fh1 b;

    public ng1(fh1 fh1Var, byte b) {
        this.a = b;
        this.b = fh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fh1 fh1Var = this.b;
        switch (b) {
            case 0:
                fh1Var.I0 = Integer.MAX_VALUE;
                fh1Var.j1();
                fh1Var.J0 = null;
                return;
            case 1:
                fh1Var.b1(false);
                fh1Var.F.f();
                return;
            default:
                fh1Var.a1();
                return;
        }
    }
}
