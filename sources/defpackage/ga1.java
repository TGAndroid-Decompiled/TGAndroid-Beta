package defpackage;
public final class ga1 implements Runnable {
    public final byte a;
    public final ab1 b;

    public ga1(ab1 ab1Var, byte b) {
        this.a = b;
        this.b = ab1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ab1 ab1Var = this.b;
        switch (b) {
            case 0:
                ab1Var.t0(false);
                return;
            default:
                ab1Var.k0();
                return;
        }
    }
}
