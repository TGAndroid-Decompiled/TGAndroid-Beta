package defpackage;

import org.telegram.messenger.Utilities;
public final class p97 extends dx3 {
    public final int[] O;
    public final z97 P;

    public p97(z97 z97Var, o97 o97Var, int i) {
        super(i, o97Var);
        this.P = z97Var;
        this.O = new int[2];
    }

    @Override
    public final void g(cx3 cx3Var) {
        z97 z97Var = this.P;
        v97 v97Var = z97Var.K;
        if (cx3Var != null) {
            if (z97Var.l0 != null) {
                cx3Var.c = true;
                float f = (dx3.f() * gl.p) / 1.3f;
                float f2 = f / 3.0f;
                cx3Var.d = f2;
                cx3Var.e = f2;
                cx3Var.a = Utilities.i(z97Var.l0.right - (0.75f * f), gl.q.x - f, 0.0f);
                cx3Var.b = z97Var.l0.bottom - (f / 2.0f);
                return;
            }
            yc2 yc2Var = z97Var.Q;
            if (yc2Var != null && yc2Var.isAttachedToWindow() && z97Var.Q.getMessageObject() != null && z97Var.Q.getMessageObject().e1() == z97Var.R) {
                yc2 yc2Var2 = z97Var.Q;
                int[] iArr = this.O;
                yc2Var2.getLocationOnScreen(iArr);
                cx3Var.c = true;
                float f3 = (dx3.f() * gl.p) / 1.3f;
                float f4 = f3 / 3.0f;
                cx3Var.d = f4;
                cx3Var.e = f4;
                float f5 = f3 / 2.0f;
                cx3Var.a = Utilities.i(((v97Var.getScaleX() * z97Var.Q.getTimeX()) + iArr[0]) - f5, gl.q.x - f3, 0.0f);
                cx3Var.b = ((v97Var.getScaleY() * z97Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
