package defpackage;
public final class he7 implements Runnable {
    public final byte a;
    public final sf7 b;
    public final jxb c;

    public he7(sf7 sf7Var, jxb jxbVar, byte b) {
        this.a = b;
        this.b = sf7Var;
        this.c = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.c;
        sf7 sf7Var = this.b;
        switch (b) {
            case 0:
                sf7Var.i(jxbVar);
                return;
            default:
                sf7Var.i(jxbVar);
                return;
        }
    }
}
