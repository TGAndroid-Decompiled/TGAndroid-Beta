package defpackage;
public final class o17 implements Runnable {
    public final byte a;
    public final g27 b;

    public o17(g27 g27Var, byte b) {
        this.a = b;
        this.b = g27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                g27Var.m0(new o17(g27Var, (byte) 1));
                return;
            default:
                g27Var.p0();
                return;
        }
    }
}
