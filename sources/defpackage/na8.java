package defpackage;

import android.view.View;
public final class na8 implements View.OnLongClickListener {
    public final byte a;
    public final xb8 b;

    public na8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                if (xb8Var.p0(true)) {
                    return false;
                }
                wx5 I = wx5.I(xb8Var.n0.w, xb8Var.f0, view);
                I.b(2131232131, rf6.M0(2131748446, null), new ka8(xb8Var, (byte) 6), false);
                if (xb8Var.o3 > 0) {
                    z = true;
                }
                I.l(2131231799, rf6.M0(2131748445, null), new ka8(xb8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                xb8Var.p0.j(xb8Var.p0(false));
                return true;
        }
    }
}
