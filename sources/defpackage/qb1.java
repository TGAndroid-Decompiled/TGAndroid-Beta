package defpackage;
public final class qb1 implements Runnable {
    public final byte a;
    public final mc1 b;

    public qb1(mc1 mc1Var, byte b) {
        this.a = b;
        this.b = mc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc1 mc1Var = this.b;
        switch (b) {
            case 0:
                mc1Var.s0(false);
                return;
            default:
                mc1Var.j0();
                return;
        }
    }
}
