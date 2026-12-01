package defpackage;
public final class py4 implements Runnable {
    public final byte a;
    public final wy4 b;

    public py4(wy4 wy4Var, byte b) {
        this.a = b;
        this.b = wy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy4 wy4Var = this.b;
        switch (b) {
            case 0:
                o8d o8dVar = wy4Var.m1;
                bb2 bb2Var = wy4Var.l1;
                if (bb2Var != null) {
                    bb2Var.d();
                }
                uy4 uy4Var = wy4Var.x1;
                if (uy4Var != null) {
                    uy4Var.setTranslationY(-o8dVar.d());
                }
                hn hnVar = wy4Var.r1;
                if (hnVar != null) {
                    hnVar.setTranslationY(-o8dVar.d());
                }
                wy4Var.y0();
                return;
            case 1:
                wy4Var.x1.performClick();
                return;
            case 2:
                wy4Var.n1.p1();
                return;
            default:
                wy4Var.dismiss();
                return;
        }
    }
}
