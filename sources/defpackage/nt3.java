package defpackage;
public final class nt3 implements Runnable {
    public final byte a;
    public final pt3 b;
    public final qt3 c;

    public nt3(pt3 pt3Var, qt3 qt3Var, byte b) {
        this.a = b;
        this.b = pt3Var;
        this.c = qt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt3 qt3Var = this.c;
        pt3 pt3Var = this.b;
        switch (b) {
            case 0:
                qt3Var.I(pt3Var.a, pt3Var.b);
                return;
            default:
                qt3Var.y(pt3Var.a, pt3Var.b);
                return;
        }
    }
}
