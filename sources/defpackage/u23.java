package defpackage;
public final class u23 implements Runnable {
    public final byte a;
    public final ef1 b;
    public final le1 c;

    public u23(ef1 ef1Var, le1 le1Var, byte b) {
        this.a = b;
        this.b = ef1Var;
        this.c = le1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le1 le1Var = this.c;
        ef1 ef1Var = this.b;
        switch (b) {
            case 0:
                ef1Var.a(le1Var);
                return;
            default:
                ef1Var.a(le1Var);
                return;
        }
    }
}
