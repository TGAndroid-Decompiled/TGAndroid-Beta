package defpackage;
public final class u15 implements Runnable {
    public final byte a;
    public final b25 b;

    public u15(b25 b25Var, byte b) {
        this.a = b;
        this.b = b25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b25 b25Var = this.b;
        switch (b) {
            case 0:
                xdd xddVar = b25Var.m1;
                ac2 ac2Var = b25Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                z15 z15Var = b25Var.x1;
                if (z15Var != null) {
                    z15Var.setTranslationY(-xddVar.d());
                }
                jo joVar = b25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-xddVar.d());
                }
                b25Var.y0();
                return;
            case 1:
                b25Var.x1.performClick();
                return;
            case 2:
                b25Var.n1.o1();
                return;
            default:
                b25Var.dismiss();
                return;
        }
    }
}
