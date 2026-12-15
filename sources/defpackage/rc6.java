package defpackage;
public final class rc6 implements Runnable {
    public final byte a;
    public final vc6 b;

    public rc6(vc6 vc6Var, byte b) {
        this.a = b;
        this.b = vc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc6 vc6Var = this.b;
        switch (b) {
            case 0:
                vc6Var.b();
                return;
            case 1:
                vc6Var.v(new k1d(), false);
                return;
            default:
                vc6Var.c();
                return;
        }
    }
}
