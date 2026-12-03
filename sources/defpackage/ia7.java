package defpackage;

import org.telegram.messenger.Utilities;
public final class ia7 extends wx3 {
    public final int[] O;
    public final sa7 P;

    public ia7(sa7 sa7Var, ha7 ha7Var, int i) {
        super(i, ha7Var);
        this.P = sa7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(vx3 vx3Var) {
        sa7 sa7Var = this.P;
        oa7 oa7Var = sa7Var.K;
        if (vx3Var != null) {
            if (sa7Var.l0 != null) {
                vx3Var.c = true;
                float f = (wx3.f() * ol.p) / 1.3f;
                float f2 = f / 3.0f;
                vx3Var.d = f2;
                vx3Var.e = f2;
                vx3Var.a = Utilities.i(sa7Var.l0.right - (0.75f * f), ol.q.x - f, 0.0f);
                vx3Var.b = sa7Var.l0.bottom - (f / 2.0f);
                return;
            }
            ld2 ld2Var = sa7Var.Q;
            if (ld2Var != null && ld2Var.isAttachedToWindow() && sa7Var.Q.getMessageObject() != null && sa7Var.Q.getMessageObject().e1() == sa7Var.R) {
                ld2 ld2Var2 = sa7Var.Q;
                int[] iArr = this.O;
                ld2Var2.getLocationOnScreen(iArr);
                vx3Var.c = true;
                float f3 = (wx3.f() * ol.p) / 1.3f;
                float f4 = f3 / 3.0f;
                vx3Var.d = f4;
                vx3Var.e = f4;
                float f5 = f3 / 2.0f;
                vx3Var.a = Utilities.i(((oa7Var.getScaleX() * sa7Var.Q.getTimeX()) + iArr[0]) - f5, ol.q.x - f3, 0.0f);
                vx3Var.b = ((oa7Var.getScaleY() * sa7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
