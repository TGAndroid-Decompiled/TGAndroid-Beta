package defpackage;

import org.telegram.messenger.Utilities;
public final class h87 extends yw3 {
    public final int[] O;
    public final r87 P;

    public h87(r87 r87Var, g87 g87Var, int i) {
        super(i, g87Var);
        this.P = r87Var;
        this.O = new int[2];
    }

    @Override
    public final void g(xw3 xw3Var) {
        r87 r87Var = this.P;
        n87 n87Var = r87Var.K;
        if (xw3Var != null) {
            if (r87Var.l0 != null) {
                xw3Var.c = true;
                float f = (yw3.f() * hm.p) / 1.3f;
                float f2 = f / 3.0f;
                xw3Var.d = f2;
                xw3Var.e = f2;
                xw3Var.a = Utilities.i(r87Var.l0.right - (0.75f * f), hm.q.x - f, 0.0f);
                xw3Var.b = r87Var.l0.bottom - (f / 2.0f);
                return;
            }
            bd2 bd2Var = r87Var.Q;
            if (bd2Var != null && bd2Var.isAttachedToWindow() && r87Var.Q.getMessageObject() != null && r87Var.Q.getMessageObject().e1() == r87Var.R) {
                bd2 bd2Var2 = r87Var.Q;
                int[] iArr = this.O;
                bd2Var2.getLocationOnScreen(iArr);
                xw3Var.c = true;
                float f3 = (yw3.f() * hm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                xw3Var.d = f4;
                xw3Var.e = f4;
                float f5 = f3 / 2.0f;
                xw3Var.a = Utilities.i(((n87Var.getScaleX() * r87Var.Q.getTimeX()) + iArr[0]) - f5, hm.q.x - f3, 0.0f);
                xw3Var.b = ((n87Var.getScaleY() * r87Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
