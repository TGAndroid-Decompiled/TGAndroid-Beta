package defpackage;

import android.view.View;
public final class gk8 implements View.OnLongClickListener {
    public final byte a;
    public final xl8 b;

    public gk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                if (xl8Var.p0(true)) {
                    return false;
                }
                y56 I = y56.I(xl8Var.n0.w, xl8Var.f0, view);
                I.b(2131232130, on6.M0(2131748492, null), new dk8(xl8Var, (byte) 6), false);
                if (xl8Var.o3 > 0) {
                    z = true;
                }
                I.l(2131231798, on6.M0(2131748491, null), new dk8(xl8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                xl8Var.p0.j(xl8Var.p0(false));
                return true;
        }
    }
}
