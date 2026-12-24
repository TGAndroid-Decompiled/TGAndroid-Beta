package defpackage;

import org.telegram.messenger.Utilities;
public final class vd7 extends wy3 {
    public final int[] O;
    public final fe7 P;

    public vd7(fe7 fe7Var, ud7 ud7Var, int i) {
        super(i, ud7Var);
        this.P = fe7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(vy3 vy3Var) {
        fe7 fe7Var = this.P;
        be7 be7Var = fe7Var.K;
        if (vy3Var != null) {
            if (fe7Var.l0 != null) {
                vy3Var.c = true;
                float f = (wy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                vy3Var.d = f2;
                vy3Var.e = f2;
                vy3Var.a = Utilities.i(fe7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                vy3Var.b = fe7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yd2 yd2Var = fe7Var.Q;
            if (yd2Var != null && yd2Var.isAttachedToWindow() && fe7Var.Q.getMessageObject() != null && fe7Var.Q.getMessageObject().i1() == fe7Var.R) {
                yd2 yd2Var2 = fe7Var.Q;
                int[] iArr = this.O;
                yd2Var2.getLocationOnScreen(iArr);
                vy3Var.c = true;
                float f3 = (wy3.f() * bm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                vy3Var.d = f4;
                vy3Var.e = f4;
                float f5 = f3 / 2.0f;
                vy3Var.a = Utilities.i(((be7Var.getScaleX() * fe7Var.Q.getTimeX()) + iArr[0]) - f5, bm.q.x - f3, 0.0f);
                vy3Var.b = ((be7Var.getScaleY() * fe7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
