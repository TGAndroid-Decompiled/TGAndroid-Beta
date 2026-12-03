package defpackage;
public final class qp1 implements Runnable {
    public final byte a;
    public final pz b;

    public qp1(pz pzVar, byte b) {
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
                dm8 dm8Var = (dm8) pzVar.g2;
                md2 md2Var = dm8Var.n;
                if (md2Var != null && md2Var.getDelegate() != null) {
                    dm8Var.n.getDelegate().l1(dm8Var.n, false);
                    return;
                }
                return;
        }
    }
}
