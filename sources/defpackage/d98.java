package defpackage;

import android.view.View;
public final class d98 implements View.OnLongClickListener {
    public final byte a;
    public final ua8 b;

    public d98(ua8 ua8Var, byte b) {
        this.a = b;
        this.b = ua8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        ua8 ua8Var = this.b;
        switch (b) {
            case 0:
                if (ua8Var.v0(true)) {
                    return false;
                }
                hx5 I = hx5.I(ua8Var.z0.w, ua8Var.r0, view);
                I.b(2131232124, ue6.M0(2131748556, null), new a98(ua8Var, (byte) 6), false);
                if (ua8Var.A3 > 0) {
                    z = true;
                }
                I.l(2131231793, ue6.M0(2131748555, null), new a98(ua8Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                ua8Var.B0.j(ua8Var.v0(false));
                return true;
        }
    }
}
