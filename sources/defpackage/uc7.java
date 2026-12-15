package defpackage;

import org.telegram.messenger.Utilities;
public final class uc7 extends vy3 {
    public final int[] O;
    public final ed7 P;

    public uc7(ed7 ed7Var, tc7 tc7Var, int i) {
        super(i, tc7Var);
        this.P = ed7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(uy3 uy3Var) {
        ed7 ed7Var = this.P;
        ad7 ad7Var = ed7Var.K;
        if (uy3Var != null) {
            if (ed7Var.l0 != null) {
                uy3Var.c = true;
                float f = (vy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                uy3Var.d = f2;
                uy3Var.e = f2;
                uy3Var.a = Utilities.i(ed7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                uy3Var.b = ed7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yd2 yd2Var = ed7Var.Q;
            if (yd2Var != null && yd2Var.isAttachedToWindow() && ed7Var.Q.getMessageObject() != null && ed7Var.Q.getMessageObject().f1() == ed7Var.R) {
                yd2 yd2Var2 = ed7Var.Q;
                int[] iArr = this.O;
                yd2Var2.getLocationOnScreen(iArr);
                uy3Var.c = true;
                float f3 = (vy3.f() * bm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                uy3Var.d = f4;
                uy3Var.e = f4;
                float f5 = f3 / 2.0f;
                uy3Var.a = Utilities.i(((ad7Var.getScaleX() * ed7Var.Q.getTimeX()) + iArr[0]) - f5, bm.q.x - f3, 0.0f);
                uy3Var.b = ((ad7Var.getScaleY() * ed7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
