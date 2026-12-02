package defpackage;
public final class jz4 implements Runnable {
    public final byte a;
    public final qz4 b;

    public jz4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                o9d o9dVar = qz4Var.m1;
                ob2 ob2Var = qz4Var.l1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                oz4 oz4Var = qz4Var.x1;
                if (oz4Var != null) {
                    oz4Var.setTranslationY(-o9dVar.d());
                }
                un unVar = qz4Var.r1;
                if (unVar != null) {
                    unVar.setTranslationY(-o9dVar.d());
                }
                qz4Var.y0();
                return;
            case 1:
                qz4Var.x1.performClick();
                return;
            case 2:
                qz4Var.n1.p1();
                return;
            default:
                qz4Var.dismiss();
                return;
        }
    }
}
