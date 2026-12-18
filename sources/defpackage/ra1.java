package defpackage;
public final class ra1 implements Runnable {
    public final byte a;
    public final nb1 b;

    public ra1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                nb1Var.s0(false);
                return;
            default:
                nb1Var.j0();
                return;
        }
    }
}
