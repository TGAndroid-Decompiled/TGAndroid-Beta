package defpackage;

import org.telegram.messenger.Utilities;
public final class vj7 extends y24 {
    public final int[] R;
    public final fk7 S;

    public vj7(fk7 fk7Var, uj7 uj7Var, int i) {
        super(i, uj7Var);
        this.S = fk7Var;
        this.R = new int[2];
    }

    @Override
    public final void g(x24 x24Var) {
        fk7 fk7Var = this.S;
        bk7 bk7Var = fk7Var.N;
        if (x24Var != null) {
            if (fk7Var.o0 != null) {
                x24Var.c = true;
                float f = (y24.f() * cn.p) / 1.3f;
                float f2 = f / 3.0f;
                x24Var.d = f2;
                x24Var.e = f2;
                x24Var.a = Utilities.i(fk7Var.o0.right - (0.75f * f), cn.q.x - f, 0.0f);
                x24Var.b = fk7Var.o0.bottom - (f / 2.0f);
                return;
            }
            eg2 eg2Var = fk7Var.T;
            if (eg2Var != null && eg2Var.isAttachedToWindow() && fk7Var.T.getMessageObject() != null && fk7Var.T.getMessageObject().i1() == fk7Var.U) {
                eg2 eg2Var2 = fk7Var.T;
                int[] iArr = this.R;
                eg2Var2.getLocationOnScreen(iArr);
                x24Var.c = true;
                float f3 = (y24.f() * cn.p) / 1.3f;
                float f4 = f3 / 3.0f;
                x24Var.d = f4;
                x24Var.e = f4;
                float f5 = f3 / 2.0f;
                x24Var.a = Utilities.i(((bk7Var.getScaleX() * fk7Var.T.getTimeX()) + iArr[0]) - f5, cn.q.x - f3, 0.0f);
                x24Var.b = ((bk7Var.getScaleY() * fk7Var.T.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
