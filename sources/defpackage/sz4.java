package defpackage;
public final class sz4 implements Runnable {
    public final byte a;
    public final zz4 b;

    public sz4(zz4 zz4Var, byte b) {
        this.a = b;
        this.b = zz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zz4 zz4Var = this.b;
        switch (b) {
            case 0:
                cbd cbdVar = zz4Var.m1;
                ob2 ob2Var = zz4Var.l1;
                if (ob2Var != null) {
                    ob2Var.d();
                }
                xz4 xz4Var = zz4Var.x1;
                if (xz4Var != null) {
                    xz4Var.setTranslationY(-cbdVar.d());
                }
                vn vnVar = zz4Var.r1;
                if (vnVar != null) {
                    vnVar.setTranslationY(-cbdVar.d());
                }
                zz4Var.y0();
                return;
            case 1:
                zz4Var.x1.performClick();
                return;
            case 2:
                zz4Var.n1.o1();
                return;
            default:
                zz4Var.dismiss();
                return;
        }
    }
}
