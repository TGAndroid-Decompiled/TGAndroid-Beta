package defpackage;

import org.telegram.messenger.Utilities;
public final class ab7 extends cy3 {
    public final int[] O;
    public final kb7 P;

    public ab7(kb7 kb7Var, za7 za7Var, int i) {
        super(i, za7Var);
        this.P = kb7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(by3 by3Var) {
        kb7 kb7Var = this.P;
        gb7 gb7Var = kb7Var.K;
        if (by3Var != null) {
            if (kb7Var.l0 != null) {
                by3Var.c = true;
                float f = (cy3.f() * ul.p) / 1.3f;
                float f2 = f / 3.0f;
                by3Var.d = f2;
                by3Var.e = f2;
                by3Var.a = Utilities.i(kb7Var.l0.right - (0.75f * f), ul.q.x - f, 0.0f);
                by3Var.b = kb7Var.l0.bottom - (f / 2.0f);
                return;
            }
            qd2 qd2Var = kb7Var.Q;
            if (qd2Var != null && qd2Var.isAttachedToWindow() && kb7Var.Q.getMessageObject() != null && kb7Var.Q.getMessageObject().f1() == kb7Var.R) {
                qd2 qd2Var2 = kb7Var.Q;
                int[] iArr = this.O;
                qd2Var2.getLocationOnScreen(iArr);
                by3Var.c = true;
                float f3 = (cy3.f() * ul.p) / 1.3f;
                float f4 = f3 / 3.0f;
                by3Var.d = f4;
                by3Var.e = f4;
                float f5 = f3 / 2.0f;
                by3Var.a = Utilities.i(((gb7Var.getScaleX() * kb7Var.Q.getTimeX()) + iArr[0]) - f5, ul.q.x - f3, 0.0f);
                by3Var.b = ((gb7Var.getScaleY() * kb7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
