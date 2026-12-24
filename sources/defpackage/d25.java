package defpackage;
public final class d25 implements Runnable {
    public final byte a;
    public final k25 b;

    public d25(k25 k25Var, byte b) {
        this.a = b;
        this.b = k25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k25 k25Var = this.b;
        switch (b) {
            case 0:
                jhd jhdVar = k25Var.m1;
                zb2 zb2Var = k25Var.l1;
                if (zb2Var != null) {
                    zb2Var.d();
                }
                i25 i25Var = k25Var.x1;
                if (i25Var != null) {
                    i25Var.setTranslationY(-jhdVar.d());
                }
                jo joVar = k25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-jhdVar.d());
                }
                k25Var.z0();
                return;
            case 1:
                k25Var.x1.performClick();
                return;
            case 2:
                k25Var.n1.p1();
                return;
            default:
                k25Var.dismiss();
                return;
        }
    }
}
