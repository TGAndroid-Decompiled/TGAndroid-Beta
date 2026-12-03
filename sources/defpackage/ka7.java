package defpackage;

import org.telegram.messenger.Utilities;
public final class ka7 extends xx3 {
    public final int[] O;
    public final ua7 P;

    public ka7(ua7 ua7Var, ja7 ja7Var, int i) {
        super(i, ja7Var);
        this.P = ua7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(wx3 wx3Var) {
        ua7 ua7Var = this.P;
        qa7 qa7Var = ua7Var.K;
        if (wx3Var != null) {
            if (ua7Var.l0 != null) {
                wx3Var.c = true;
                float f = (xx3.f() * pl.p) / 1.3f;
                float f2 = f / 3.0f;
                wx3Var.d = f2;
                wx3Var.e = f2;
                wx3Var.a = Utilities.i(ua7Var.l0.right - (0.75f * f), pl.q.x - f, 0.0f);
                wx3Var.b = ua7Var.l0.bottom - (f / 2.0f);
                return;
            }
            md2 md2Var = ua7Var.Q;
            if (md2Var != null && md2Var.isAttachedToWindow() && ua7Var.Q.getMessageObject() != null && ua7Var.Q.getMessageObject().f1() == ua7Var.R) {
                md2 md2Var2 = ua7Var.Q;
                int[] iArr = this.O;
                md2Var2.getLocationOnScreen(iArr);
                wx3Var.c = true;
                float f3 = (xx3.f() * pl.p) / 1.3f;
                float f4 = f3 / 3.0f;
                wx3Var.d = f4;
                wx3Var.e = f4;
                float f5 = f3 / 2.0f;
                wx3Var.a = Utilities.i(((qa7Var.getScaleX() * ua7Var.Q.getTimeX()) + iArr[0]) - f5, pl.q.x - f3, 0.0f);
                wx3Var.b = ((qa7Var.getScaleY() * ua7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
