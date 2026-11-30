package defpackage;
public final class cc4 implements Runnable {
    public final byte a;
    public final jc4 b;
    public final ic4 c;

    public cc4(jc4 jc4Var, ic4 ic4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
        this.c = ic4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ic4 ic4Var = this.c;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                jc4Var.k(ic4Var, null);
                ic4Var.f.freeResources();
                return;
            default:
                ic4Var.l = null;
                jc4Var.H0.remove(ic4Var);
                ic4Var.k = true;
                return;
        }
    }
}
