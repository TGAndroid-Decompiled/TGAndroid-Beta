package defpackage;
public final class r15 implements Runnable {
    public final byte a;
    public final y15 b;

    public r15(y15 y15Var, byte b) {
        this.a = b;
        this.b = y15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                mdd mddVar = y15Var.m1;
                ac2 ac2Var = y15Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                w15 w15Var = y15Var.x1;
                if (w15Var != null) {
                    w15Var.setTranslationY(-mddVar.d());
                }
                jo joVar = y15Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-mddVar.d());
                }
                y15Var.y0();
                return;
            case 1:
                y15Var.x1.performClick();
                return;
            case 2:
                y15Var.n1.o1();
                return;
            default:
                y15Var.dismiss();
                return;
        }
    }
}
