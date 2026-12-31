package defpackage;
public final class i05 implements Runnable {
    public final byte a;
    public final q05 b;

    public i05(q05 q05Var, byte b) {
        this.a = b;
        this.b = q05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.b;
        switch (b) {
            case 0:
                ybg ybgVar = q05Var.q1;
                ma2 ma2Var = q05Var.p1;
                if (ma2Var != null) {
                    ma2Var.d();
                }
                o05 o05Var = q05Var.B1;
                if (o05Var != null) {
                    o05Var.setTranslationY(-ybgVar.d());
                }
                xo xoVar = q05Var.v1;
                if (xoVar != null) {
                    xoVar.setTranslationY(-ybgVar.d());
                }
                q05Var.y0();
                return;
            case 1:
                q05Var.B1.performClick();
                return;
            case 2:
                q05Var.r1.w1();
                return;
            default:
                q05Var.dismiss();
                return;
        }
    }
}
