package defpackage;
public final class mp1 implements Runnable {
    public final byte a;
    public final oz b;

    public mp1(oz ozVar, byte b) {
        this.a = b;
        this.b = ozVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz ozVar = this.b;
        switch (b) {
            case 0:
                ol.F3(ozVar);
                return;
            default:
                dm8 dm8Var = (dm8) ozVar.g2;
                ld2 ld2Var = dm8Var.n;
                if (ld2Var != null && ld2Var.getDelegate() != null) {
                    dm8Var.n.getDelegate().l1(dm8Var.n, false);
                    return;
                }
                return;
        }
    }
}
