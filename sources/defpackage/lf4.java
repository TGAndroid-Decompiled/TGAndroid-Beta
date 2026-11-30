package defpackage;
public final class lf4 implements Runnable {
    public final byte a;
    public final kg4 b;

    public lf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                kg4Var.n0();
                return;
            default:
                kg4Var.m0();
                return;
        }
    }
}
