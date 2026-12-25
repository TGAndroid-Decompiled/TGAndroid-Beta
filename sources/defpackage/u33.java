package defpackage;
public final class u33 implements Runnable {
    public final byte a;
    public final cg1 b;
    public final jf1 c;

    public u33(cg1 cg1Var, jf1 jf1Var, byte b) {
        this.a = b;
        this.b = cg1Var;
        this.c = jf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jf1 jf1Var = this.c;
        cg1 cg1Var = this.b;
        switch (b) {
            case 0:
                cg1Var.a(jf1Var);
                return;
            default:
                cg1Var.a(jf1Var);
                return;
        }
    }
}
