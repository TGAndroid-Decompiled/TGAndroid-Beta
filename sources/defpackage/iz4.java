package defpackage;
public final class iz4 implements Runnable {
    public final byte a;
    public final pz4 b;

    public iz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                n9d n9dVar = pz4Var.m1;
                ob2 ob2Var = pz4Var.l1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                nz4 nz4Var = pz4Var.x1;
                if (nz4Var != null) {
                    nz4Var.setTranslationY(-n9dVar.d());
                }
                un unVar = pz4Var.r1;
                if (unVar != null) {
                    unVar.setTranslationY(-n9dVar.d());
                }
                pz4Var.y0();
                return;
            case 1:
                pz4Var.x1.performClick();
                return;
            case 2:
                pz4Var.n1.p1();
                return;
            default:
                pz4Var.dismiss();
                return;
        }
    }
}
