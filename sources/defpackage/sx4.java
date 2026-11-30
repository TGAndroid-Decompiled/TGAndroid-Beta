package defpackage;
public final class sx4 implements Runnable {
    public final byte a;
    public final zx4 b;

    public sx4(zx4 zx4Var, byte b) {
        this.a = b;
        this.b = zx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zx4 zx4Var = this.b;
        switch (b) {
            case 0:
                k7d k7dVar = zx4Var.q1;
                ha2 ha2Var = zx4Var.p1;
                if (ha2Var != null) {
                    ha2Var.d();
                }
                xx4 xx4Var = zx4Var.B1;
                if (xx4Var != null) {
                    xx4Var.setTranslationY(-k7dVar.d());
                }
                in inVar = zx4Var.v1;
                if (inVar != null) {
                    inVar.setTranslationY(-k7dVar.d());
                }
                zx4Var.E0();
                return;
            case 1:
                zx4Var.B1.performClick();
                return;
            case 2:
                zx4Var.r1.p1();
                return;
            default:
                zx4Var.dismiss();
                return;
        }
    }
}
