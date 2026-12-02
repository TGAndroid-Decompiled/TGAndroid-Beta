package defpackage;

import org.telegram.messenger.Utilities;
public final class ja7 extends wx3 {
    public final int[] O;
    public final ta7 P;

    public ja7(ta7 ta7Var, ia7 ia7Var, int i) {
        super(i, ia7Var);
        this.P = ta7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(vx3 vx3Var) {
        ta7 ta7Var = this.P;
        pa7 pa7Var = ta7Var.K;
        if (vx3Var != null) {
            if (ta7Var.l0 != null) {
                vx3Var.c = true;
                float f = (wx3.f() * ol.p) / 1.3f;
                float f2 = f / 3.0f;
                vx3Var.d = f2;
                vx3Var.e = f2;
                vx3Var.a = Utilities.i(ta7Var.l0.right - (0.75f * f), ol.q.x - f, 0.0f);
                vx3Var.b = ta7Var.l0.bottom - (f / 2.0f);
                return;
            }
            ld2 ld2Var = ta7Var.Q;
            if (ld2Var != null && ld2Var.isAttachedToWindow() && ta7Var.Q.getMessageObject() != null && ta7Var.Q.getMessageObject().e1() == ta7Var.R) {
                ld2 ld2Var2 = ta7Var.Q;
                int[] iArr = this.O;
                ld2Var2.getLocationOnScreen(iArr);
                vx3Var.c = true;
                float f3 = (wx3.f() * ol.p) / 1.3f;
                float f4 = f3 / 3.0f;
                vx3Var.d = f4;
                vx3Var.e = f4;
                float f5 = f3 / 2.0f;
                vx3Var.a = Utilities.i(((pa7Var.getScaleX() * ta7Var.Q.getTimeX()) + iArr[0]) - f5, ol.q.x - f3, 0.0f);
                vx3Var.b = ((pa7Var.getScaleY() * ta7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
