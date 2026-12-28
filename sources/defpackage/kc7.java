package defpackage;

import org.telegram.messenger.Utilities;
public final class kc7 extends rz3 {
    public final int[] R;
    public final vc7 S;

    public kc7(vc7 vc7Var, jc7 jc7Var, int i) {
        super(i, jc7Var);
        this.S = vc7Var;
        this.R = new int[2];
    }

    @Override
    public final void g(qz3 qz3Var) {
        vc7 vc7Var = this.S;
        qc7 qc7Var = vc7Var.N;
        if (qz3Var != null) {
            if (vc7Var.o0 != null) {
                qz3Var.c = true;
                float f = (rz3.f() * nm.p) / 1.3f;
                float f2 = f / 3.0f;
                qz3Var.d = f2;
                qz3Var.e = f2;
                qz3Var.a = Utilities.i(vc7Var.o0.right - (0.75f * f), nm.q.x - f, 0.0f);
                qz3Var.b = vc7Var.o0.bottom - (f / 2.0f);
                return;
            }
            od2 od2Var = vc7Var.T;
            if (od2Var != null && od2Var.isAttachedToWindow() && vc7Var.T.getMessageObject() != null && vc7Var.T.getMessageObject().j1() == vc7Var.U) {
                od2 od2Var2 = vc7Var.T;
                int[] iArr = this.R;
                od2Var2.getLocationOnScreen(iArr);
                qz3Var.c = true;
                float f3 = (rz3.f() * nm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                qz3Var.d = f4;
                qz3Var.e = f4;
                float f5 = f3 / 2.0f;
                qz3Var.a = Utilities.i(((qc7Var.getScaleX() * vc7Var.T.getTimeX()) + iArr[0]) - f5, nm.q.x - f3, 0.0f);
                qz3Var.b = ((qc7Var.getScaleY() * vc7Var.T.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
