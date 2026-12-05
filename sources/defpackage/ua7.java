package defpackage;

import org.telegram.messenger.Utilities;
public final class ua7 extends yx3 {
    public final int[] O;
    public final eb7 P;

    public ua7(eb7 eb7Var, ta7 ta7Var, int i) {
        super(i, ta7Var);
        this.P = eb7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(xx3 xx3Var) {
        eb7 eb7Var = this.P;
        ab7 ab7Var = eb7Var.K;
        if (xx3Var != null) {
            if (eb7Var.l0 != null) {
                xx3Var.c = true;
                float f = (yx3.f() * pl.p) / 1.3f;
                float f2 = f / 3.0f;
                xx3Var.d = f2;
                xx3Var.e = f2;
                xx3Var.a = Utilities.i(eb7Var.l0.right - (0.75f * f), pl.q.x - f, 0.0f);
                xx3Var.b = eb7Var.l0.bottom - (f / 2.0f);
                return;
            }
            ld2 ld2Var = eb7Var.Q;
            if (ld2Var != null && ld2Var.isAttachedToWindow() && eb7Var.Q.getMessageObject() != null && eb7Var.Q.getMessageObject().f1() == eb7Var.R) {
                ld2 ld2Var2 = eb7Var.Q;
                int[] iArr = this.O;
                ld2Var2.getLocationOnScreen(iArr);
                xx3Var.c = true;
                float f3 = (yx3.f() * pl.p) / 1.3f;
                float f4 = f3 / 3.0f;
                xx3Var.d = f4;
                xx3Var.e = f4;
                float f5 = f3 / 2.0f;
                xx3Var.a = Utilities.i(((ab7Var.getScaleX() * eb7Var.Q.getTimeX()) + iArr[0]) - f5, pl.q.x - f3, 0.0f);
                xx3Var.b = ((ab7Var.getScaleY() * eb7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
