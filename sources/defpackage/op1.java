package defpackage;
public final class op1 implements Runnable {
    public final byte a;
    public final pz b;

    public op1(pz pzVar, byte b) {
        this.a = b;
        this.b = pzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz pzVar = this.b;
        switch (b) {
            case 0:
                pl.G3(pzVar);
                return;
            default:
                kn8 kn8Var = (kn8) pzVar.g2;
                ld2 ld2Var = kn8Var.n;
                if (ld2Var != null && ld2Var.getDelegate() != null) {
                    kn8Var.n.getDelegate().m1(kn8Var.n, false);
                    return;
                }
                return;
        }
    }
}
