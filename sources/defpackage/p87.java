package defpackage;

import org.telegram.messenger.Utilities;
public final class p87 extends fw3 {
    public final int[] O;
    public final z87 P;

    public p87(z87 z87Var, o87 o87Var, int i) {
        super(i, o87Var);
        this.P = z87Var;
        this.O = new int[2];
    }

    @Override
    public final void g(ew3 ew3Var) {
        z87 z87Var = this.P;
        v87 v87Var = z87Var.K;
        if (ew3Var != null) {
            if (z87Var.l0 != null) {
                ew3Var.c = true;
                float f = (fw3.f() * hl.p) / 1.3f;
                float f2 = f / 3.0f;
                ew3Var.d = f2;
                ew3Var.e = f2;
                ew3Var.a = Utilities.i(z87Var.l0.right - (0.75f * f), hl.q.x - f, 0.0f);
                ew3Var.b = z87Var.l0.bottom - (f / 2.0f);
                return;
            }
            fc2 fc2Var = z87Var.Q;
            if (fc2Var != null && fc2Var.isAttachedToWindow() && z87Var.Q.getMessageObject() != null && z87Var.Q.getMessageObject().e1() == z87Var.R) {
                fc2 fc2Var2 = z87Var.Q;
                int[] iArr = this.O;
                fc2Var2.getLocationOnScreen(iArr);
                ew3Var.c = true;
                float f3 = (fw3.f() * hl.p) / 1.3f;
                float f4 = f3 / 3.0f;
                ew3Var.d = f4;
                ew3Var.e = f4;
                float f5 = f3 / 2.0f;
                ew3Var.a = Utilities.i(((v87Var.getScaleX() * z87Var.Q.getTimeX()) + iArr[0]) - f5, hl.q.x - f3, 0.0f);
                ew3Var.b = ((v87Var.getScaleY() * z87Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
