package defpackage;

import org.telegram.messenger.Utilities;
public final class gj7 extends w24 {
    public final int[] R;
    public final qj7 S;

    public gj7(qj7 qj7Var, fj7 fj7Var, int i) {
        super(i, fj7Var);
        this.S = qj7Var;
        this.R = new int[2];
    }

    @Override
    public final void g(v24 v24Var) {
        qj7 qj7Var = this.S;
        mj7 mj7Var = qj7Var.N;
        if (v24Var != null) {
            if (qj7Var.o0 != null) {
                v24Var.c = true;
                float f = (w24.f() * cn.p) / 1.3f;
                float f2 = f / 3.0f;
                v24Var.d = f2;
                v24Var.e = f2;
                v24Var.a = Utilities.i(qj7Var.o0.right - (0.75f * f), cn.q.x - f, 0.0f);
                v24Var.b = qj7Var.o0.bottom - (f / 2.0f);
                return;
            }
            dg2 dg2Var = qj7Var.T;
            if (dg2Var != null && dg2Var.isAttachedToWindow() && qj7Var.T.getMessageObject() != null && qj7Var.T.getMessageObject().i1() == qj7Var.U) {
                dg2 dg2Var2 = qj7Var.T;
                int[] iArr = this.R;
                dg2Var2.getLocationOnScreen(iArr);
                v24Var.c = true;
                float f3 = (w24.f() * cn.p) / 1.3f;
                float f4 = f3 / 3.0f;
                v24Var.d = f4;
                v24Var.e = f4;
                float f5 = f3 / 2.0f;
                v24Var.a = Utilities.i(((mj7Var.getScaleX() * qj7Var.T.getTimeX()) + iArr[0]) - f5, cn.q.x - f3, 0.0f);
                v24Var.b = ((mj7Var.getScaleY() * qj7Var.T.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
