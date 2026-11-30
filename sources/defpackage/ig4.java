package defpackage;
public final class ig4 implements Runnable {
    public final byte a;
    public final kg4 b;

    public ig4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                kg4Var.d();
                return;
            case 1:
                kg4Var.a();
                return;
            default:
                kg4Var.b(kg4Var.E);
                return;
        }
    }
}
