package defpackage;

import org.telegram.messenger.Utilities;
public final class fc7 extends hy3 {
    public final int[] O;
    public final pc7 P;

    public fc7(pc7 pc7Var, ec7 ec7Var, int i) {
        super(i, ec7Var);
        this.P = pc7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(gy3 gy3Var) {
        pc7 pc7Var = this.P;
        lc7 lc7Var = pc7Var.K;
        if (gy3Var != null) {
            if (pc7Var.l0 != null) {
                gy3Var.c = true;
                float f = (hy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                gy3Var.d = f2;
                gy3Var.e = f2;
                gy3Var.a = Utilities.i(pc7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                gy3Var.b = pc7Var.l0.bottom - (f / 2.0f);
                return;
            }
            vd2 vd2Var = pc7Var.Q;
            if (vd2Var != null && vd2Var.isAttachedToWindow() && pc7Var.Q.getMessageObject() != null && pc7Var.Q.getMessageObject().f1() == pc7Var.R) {
                vd2 vd2Var2 = pc7Var.Q;
                int[] iArr = this.O;
                vd2Var2.getLocationOnScreen(iArr);
                gy3Var.c = true;
                float f3 = (hy3.f() * bm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                gy3Var.d = f4;
                gy3Var.e = f4;
                float f5 = f3 / 2.0f;
                gy3Var.a = Utilities.i(((lc7Var.getScaleX() * pc7Var.Q.getTimeX()) + iArr[0]) - f5, bm.q.x - f3, 0.0f);
                gy3Var.b = ((lc7Var.getScaleY() * pc7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
