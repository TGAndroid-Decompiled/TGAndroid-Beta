package defpackage;
public final class jz2 implements Runnable {
    public final byte a;
    public final bd1 b;
    public final jc1 c;

    public jz2(bd1 bd1Var, jc1 jc1Var, byte b) {
        this.a = b;
        this.b = bd1Var;
        this.c = jc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jc1 jc1Var = this.c;
        bd1 bd1Var = this.b;
        switch (b) {
            case 0:
                bd1Var.a(jc1Var);
                return;
            default:
                bd1Var.a(jc1Var);
                return;
        }
    }
}
