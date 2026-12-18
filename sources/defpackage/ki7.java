package defpackage;

import org.telegram.messenger.Utilities;
public final class ki7 extends q14 {
    public final int[] R;
    public final ui7 S;

    public ki7(ui7 ui7Var, ji7 ji7Var, int i) {
        super(i, ji7Var);
        this.S = ui7Var;
        this.R = new int[2];
    }

    @Override
    public final void g(p14 p14Var) {
        ui7 ui7Var = this.S;
        qi7 qi7Var = ui7Var.N;
        if (p14Var != null) {
            if (ui7Var.o0 != null) {
                p14Var.c = true;
                float f = (q14.f() * cm.p) / 1.3f;
                float f2 = f / 3.0f;
                p14Var.d = f2;
                p14Var.e = f2;
                p14Var.a = Utilities.i(ui7Var.o0.right - (0.75f * f), cm.q.x - f, 0.0f);
                p14Var.b = ui7Var.o0.bottom - (f / 2.0f);
                return;
            }
            bf2 bf2Var = ui7Var.T;
            if (bf2Var != null && bf2Var.isAttachedToWindow() && ui7Var.T.getMessageObject() != null && ui7Var.T.getMessageObject().f1() == ui7Var.U) {
                bf2 bf2Var2 = ui7Var.T;
                int[] iArr = this.R;
                bf2Var2.getLocationOnScreen(iArr);
                p14Var.c = true;
                float f3 = (q14.f() * cm.p) / 1.3f;
                float f4 = f3 / 3.0f;
                p14Var.d = f4;
                p14Var.e = f4;
                float f5 = f3 / 2.0f;
                p14Var.a = Utilities.i(((qi7Var.getScaleX() * ui7Var.T.getTimeX()) + iArr[0]) - f5, cm.q.x - f3, 0.0f);
                p14Var.b = ((qi7Var.getScaleY() * ui7Var.T.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
