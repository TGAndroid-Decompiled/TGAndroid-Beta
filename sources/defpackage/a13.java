package defpackage;
public final class a13 implements Runnable {
    public final byte a;
    public final fe1 b;
    public final md1 c;

    public a13(fe1 fe1Var, md1 md1Var, byte b) {
        this.a = b;
        this.b = fe1Var;
        this.c = md1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        md1 md1Var = this.c;
        fe1 fe1Var = this.b;
        switch (b) {
            case 0:
                fe1Var.a(md1Var);
                return;
            default:
                fe1Var.a(md1Var);
                return;
        }
    }
}
