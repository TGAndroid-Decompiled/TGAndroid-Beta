package defpackage;
public final class p72 implements Runnable {
    public final byte a;
    public final nu3 b;

    public p72(nu3 nu3Var, byte b) {
        this.a = b;
        this.b = nu3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu3 nu3Var = this.b;
        switch (b) {
            case 0:
                mu3 mu3Var = nu3Var.d;
                mu3Var.requestFocus();
                hl.F3(mu3Var);
                return;
            default:
                hl.u1(nu3Var.d);
                return;
        }
    }
}
