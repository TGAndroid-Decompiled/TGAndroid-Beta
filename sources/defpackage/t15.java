package defpackage;
public final class t15 implements Runnable {
    public final byte a;
    public final a25 b;

    public t15(a25 a25Var, byte b) {
        this.a = b;
        this.b = a25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a25 a25Var = this.b;
        switch (b) {
            case 0:
                vdd vddVar = a25Var.m1;
                ac2 ac2Var = a25Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                y15 y15Var = a25Var.x1;
                if (y15Var != null) {
                    y15Var.setTranslationY(-vddVar.d());
                }
                jo joVar = a25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-vddVar.d());
                }
                a25Var.y0();
                return;
            case 1:
                a25Var.x1.performClick();
                return;
            case 2:
                a25Var.n1.o1();
                return;
            default:
                a25Var.dismiss();
                return;
        }
    }
}
