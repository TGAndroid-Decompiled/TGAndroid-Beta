package defpackage;
public final class ur5 implements Runnable {
    public final byte a;
    public final wr5 b;
    public final r38 c;

    public ur5(wr5 wr5Var, r38 r38Var, byte b) {
        this.a = b;
        this.b = wr5Var;
        this.c = r38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r38 r38Var = this.c;
        wr5 wr5Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new ur5(wr5Var, r38Var, (byte) 1));
                return;
            default:
                wr5Var.i = r38Var.a;
                return;
        }
    }
}
