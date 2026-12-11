package defpackage;

import org.telegram.messenger.Utilities;
public final class tb7 extends ey3 {
    public final int[] O;
    public final dc7 P;

    public tb7(dc7 dc7Var, sb7 sb7Var, int i) {
        super(i, sb7Var);
        this.P = dc7Var;
        this.O = new int[2];
    }

    @Override
    public final void g(dy3 dy3Var) {
        dc7 dc7Var = this.P;
        zb7 zb7Var = dc7Var.K;
        if (dy3Var != null) {
            if (dc7Var.l0 != null) {
                dy3Var.c = true;
                float f = (ey3.f() * am.p) / 1.3f;
                float f2 = f / 3.0f;
                dy3Var.d = f2;
                dy3Var.e = f2;
                dy3Var.a = Utilities.i(dc7Var.l0.right - (0.75f * f), am.q.x - f, 0.0f);
                dy3Var.b = dc7Var.l0.bottom - (f / 2.0f);
                return;
            }
            td2 td2Var = dc7Var.Q;
            if (td2Var != null && td2Var.isAttachedToWindow() && dc7Var.Q.getMessageObject() != null && dc7Var.Q.getMessageObject().f1() == dc7Var.R) {
                td2 td2Var2 = dc7Var.Q;
                int[] iArr = this.O;
                td2Var2.getLocationOnScreen(iArr);
                dy3Var.c = true;
                float f3 = (ey3.f() * am.p) / 1.3f;
                float f4 = f3 / 3.0f;
                dy3Var.d = f4;
                dy3Var.e = f4;
                float f5 = f3 / 2.0f;
                dy3Var.a = Utilities.i(((zb7Var.getScaleX() * dc7Var.Q.getTimeX()) + iArr[0]) - f5, am.q.x - f3, 0.0f);
                dy3Var.b = ((zb7Var.getScaleY() * dc7Var.Q.getTimeY()) + iArr[1]) - f5;
            }
        }
    }
}
