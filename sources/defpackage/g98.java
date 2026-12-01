package defpackage;

import android.view.View;
public final class g98 implements View.OnLongClickListener {
    public final byte a;
    public final xa8 b;

    public g98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                if (xa8Var.v0(true)) {
                    return false;
                }
                ix5 I = ix5.I(xa8Var.z0.w, xa8Var.r0, view);
                I.b(2131232124, ve6.M0(2131748556, null), new d98(xa8Var, (byte) 6), false);
                if (xa8Var.A3 > 0) {
                    z = true;
                }
                I.l(2131231793, ve6.M0(2131748555, null), new d98(xa8Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                xa8Var.B0.j(xa8Var.v0(false));
                return true;
        }
    }
}
