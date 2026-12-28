package defpackage;
public final class fa1 implements Runnable {
    public final byte a;
    public final za1 b;

    public fa1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.t0(false);
                return;
            default:
                za1Var.k0();
                return;
        }
    }
}
