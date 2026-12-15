package defpackage;

import org.telegram.messenger.Utilities;
public final class rc7 extends uy3 {
    public final int[] O;
    public final bd7 P;

    public rc7(bd7 bd7Var, qc7 qc7Var, int i) {
        super(i, qc7Var);
        this.P = bd7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(ty3 ty3Var) {
        bd7 bd7Var = this.P;
        xc7 xc7Var = bd7Var.K;
        if (ty3Var != null) {
            if (bd7Var.l0 != null) {
                ty3Var.c = true;
                float f = (uy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                ty3Var.d = f2;
                ty3Var.e = f2;
                ty3Var.a = Utilities.i(bd7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                ty3Var.b = bd7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yd2 yd2Var = bd7Var.Q;
            if (yd2Var != null && yd2Var.isAttachedToWindow() && bd7Var.Q.getMessageObject() != null && bd7Var.Q.getMessageObject().f1() == bd7Var.R) {
                yd2 yd2Var2 = bd7Var.Q;
                int[] iArr = this.O;
                yd2Var2.getLocationOnScreen(iArr);
                ty3Var.c = true;
                float f3 = (uy3.f() * bm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                ty3Var.d = f4;
                ty3Var.e = f4;
                float f5 = f3 / 2.0f;
                ty3Var.a = Utilities.i(((xc7Var.getScaleX() * bd7Var.Q.getTimeX()) + iArr[0]) - f5, bm.q.x - f3, 0.0f);
                ty3Var.b = ((xc7Var.getScaleY() * bd7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
