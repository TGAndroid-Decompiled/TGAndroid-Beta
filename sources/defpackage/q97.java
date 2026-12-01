package defpackage;

import org.telegram.messenger.Utilities;
public final class q97 extends dx3 {
    public final int[] O;
    public final aa7 P;

    public q97(aa7 aa7Var, p97 p97Var, int i) {
        super(i, p97Var);
        this.P = aa7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(cx3 cx3Var) {
        aa7 aa7Var = this.P;
        w97 w97Var = aa7Var.K;
        if (cx3Var != null) {
            if (aa7Var.l0 != null) {
                cx3Var.c = true;
                float f = (dx3.f() * gl.p) / 1.3f;
                float f2 = f / 3.0f;
                cx3Var.d = f2;
                cx3Var.e = f2;
                cx3Var.a = Utilities.i(aa7Var.l0.right - (0.75f * f), gl.q.x - f, 0.0f);
                cx3Var.b = aa7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yc2 yc2Var = aa7Var.Q;
            if (yc2Var != null && yc2Var.isAttachedToWindow() && aa7Var.Q.getMessageObject() != null && aa7Var.Q.getMessageObject().e1() == aa7Var.R) {
                yc2 yc2Var2 = aa7Var.Q;
                int[] iArr = this.O;
                yc2Var2.getLocationOnScreen(iArr);
                cx3Var.c = true;
                float f3 = (dx3.f() * gl.p) / 1.3f;
                float f4 = f3 / 3.0f;
                cx3Var.d = f4;
                cx3Var.e = f4;
                float f5 = f3 / 2.0f;
                cx3Var.a = Utilities.i(((w97Var.getScaleX() * aa7Var.Q.getTimeX()) + iArr[0]) - f5, gl.q.x - f3, 0.0f);
                cx3Var.b = ((w97Var.getScaleY() * aa7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
