package defpackage;

import android.view.View;
public final class d88 implements View.OnLongClickListener {
    public final byte a;
    public final t98 b;

    public d88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                if (t98Var.v0(true)) {
                    return false;
                }
                jw5 I = jw5.I(t98Var.z0.w, t98Var.r0, view);
                I.b(2131232124, xd6.M0(2131748556, null), new a88(t98Var, (byte) 6), false);
                if (t98Var.A3 > 0) {
                    z = true;
                }
                I.l(2131231793, xd6.M0(2131748555, null), new a88(t98Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                t98Var.B0.j(t98Var.v0(false));
                return true;
        }
    }
}
