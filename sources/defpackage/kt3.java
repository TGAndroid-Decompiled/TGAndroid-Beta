package defpackage;
public final class kt3 implements Runnable {
    public final byte a;
    public final mt3 b;
    public final nt3 c;

    public kt3(mt3 mt3Var, nt3 nt3Var, byte b) {
        this.a = b;
        this.b = mt3Var;
        this.c = nt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt3 nt3Var = this.c;
        mt3 mt3Var = this.b;
        switch (b) {
            case 0:
                nt3Var.J(mt3Var.a, mt3Var.b);
                return;
            default:
                nt3Var.y(mt3Var.a, mt3Var.b);
                return;
        }
    }
}
