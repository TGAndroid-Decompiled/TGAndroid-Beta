package defpackage;
public final class sf1 implements Runnable {
    public final byte a;
    public final kg1 b;

    public sf1(kg1 kg1Var, byte b) {
        this.a = b;
        this.b = kg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg1 kg1Var = this.b;
        switch (b) {
            case 0:
                kg1Var.I0 = Integer.MAX_VALUE;
                kg1Var.h1();
                kg1Var.J0 = null;
                return;
            case 1:
                kg1Var.Z0(false);
                kg1Var.F.f();
                return;
            default:
                kg1Var.Y0();
                return;
        }
    }
}
