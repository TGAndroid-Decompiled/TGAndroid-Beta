package defpackage;

import org.telegram.messenger.Utilities;
public final class oc7 extends sy3 {
    public final int[] O;
    public final yc7 P;

    public oc7(yc7 yc7Var, nc7 nc7Var, int i) {
        super(i, nc7Var);
        this.P = yc7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(ry3 ry3Var) {
        yc7 yc7Var = this.P;
        uc7 uc7Var = yc7Var.K;
        if (ry3Var != null) {
            if (yc7Var.l0 != null) {
                ry3Var.c = true;
                float f = (sy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                ry3Var.d = f2;
                ry3Var.e = f2;
                ry3Var.a = Utilities.i(yc7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                ry3Var.b = yc7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yd2 yd2Var = yc7Var.Q;
            if (yd2Var != null && yd2Var.isAttachedToWindow() && yc7Var.Q.getMessageObject() != null && yc7Var.Q.getMessageObject().f1() == yc7Var.R) {
                yd2 yd2Var2 = yc7Var.Q;
                int[] iArr = this.O;
                yd2Var2.getLocationOnScreen(iArr);
                ry3Var.c = true;
                float f3 = (sy3.f() * bm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                ry3Var.d = f4;
                ry3Var.e = f4;
                float f5 = f3 / 2.0f;
                ry3Var.a = Utilities.i(((uc7Var.getScaleX() * yc7Var.Q.getTimeX()) + iArr[0]) - f5, bm.q.x - f3, 0.0f);
                ry3Var.b = ((uc7Var.getScaleY() * yc7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
