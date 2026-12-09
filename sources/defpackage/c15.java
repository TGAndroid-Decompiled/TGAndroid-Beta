package defpackage;
public final class c15 implements Runnable {
    public final byte a;
    public final j15 b;

    public c15(j15 j15Var, byte b) {
        this.a = b;
        this.b = j15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j15 j15Var = this.b;
        switch (b) {
            case 0:
                bcd bcdVar = j15Var.m1;
                yb2 yb2Var = j15Var.l1;
                if (yb2Var != null) {
                    yb2Var.d();
                }
                h15 h15Var = j15Var.x1;
                if (h15Var != null) {
                    h15Var.setTranslationY(-bcdVar.d());
                }
                io ioVar = j15Var.r1;
                if (ioVar != null) {
                    ioVar.setTranslationY(-bcdVar.d());
                }
                j15Var.y0();
                return;
            case 1:
                j15Var.x1.performClick();
                return;
            case 2:
                j15Var.n1.o1();
                return;
            default:
                j15Var.dismiss();
                return;
        }
    }
}
