package defpackage;
public final class lp1 implements Runnable {
    public final byte a;
    public final pz b;

    public lp1(pz pzVar, byte b) {
        this.a = b;
        this.b = pzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz pzVar = this.b;
        switch (b) {
            case 0:
                hm.E3(pzVar);
                return;
            default:
                jj8 jj8Var = (jj8) pzVar.g2;
                bd2 bd2Var = jj8Var.n;
                if (bd2Var != null && bd2Var.getDelegate() != null) {
                    jj8Var.n.getDelegate().l1(jj8Var.n, false);
                    return;
                }
                return;
        }
    }
}
