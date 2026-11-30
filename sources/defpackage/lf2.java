package defpackage;
public final class lf2 implements Runnable {
    public final byte a;
    public final kg2 b;

    public lf2(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 0:
                kg2Var.s0();
                return;
            default:
                kg2Var.getMessagesController().e3(0, kg2Var.N, true);
                return;
        }
    }
}
