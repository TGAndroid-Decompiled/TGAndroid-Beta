package defpackage;
public final class oy4 implements Runnable {
    public final byte a;
    public final vy4 b;

    public oy4(vy4 vy4Var, byte b) {
        this.a = b;
        this.b = vy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy4 vy4Var = this.b;
        switch (b) {
            case 0:
                l8d l8dVar = vy4Var.m1;
                bb2 bb2Var = vy4Var.l1;
                if (bb2Var != null) {
                    bb2Var.d();
                }
                ty4 ty4Var = vy4Var.x1;
                if (ty4Var != null) {
                    ty4Var.setTranslationY(-l8dVar.d());
                }
                hn hnVar = vy4Var.r1;
                if (hnVar != null) {
                    hnVar.setTranslationY(-l8dVar.d());
                }
                vy4Var.y0();
                return;
            case 1:
                vy4Var.x1.performClick();
                return;
            case 2:
                vy4Var.n1.p1();
                return;
            default:
                vy4Var.dismiss();
                return;
        }
    }
}
