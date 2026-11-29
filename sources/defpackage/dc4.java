package defpackage;
public final class dc4 implements Runnable {
    public final byte a;
    public final kc4 b;
    public final jc4 c;

    public dc4(kc4 kc4Var, jc4 jc4Var, byte b) {
        this.a = b;
        this.b = kc4Var;
        this.c = jc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jc4 jc4Var = this.c;
        kc4 kc4Var = this.b;
        switch (b) {
            case 0:
                kc4Var.k(jc4Var, null);
                jc4Var.f.freeResources();
                return;
            default:
                jc4Var.l = null;
                kc4Var.H0.remove(jc4Var);
                jc4Var.k = true;
                return;
        }
    }
}
