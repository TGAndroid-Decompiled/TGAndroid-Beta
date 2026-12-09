package defpackage;
public final class ec6 implements Runnable {
    public final byte a;
    public final fc6 b;
    public final jc6 c;

    public ec6(fc6 fc6Var, jc6 jc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
        this.c = jc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jc6 jc6Var = this.c;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                fc6Var.l(jc6Var, false);
                return;
            default:
                fc6Var.l(jc6Var, false);
                return;
        }
    }
}
