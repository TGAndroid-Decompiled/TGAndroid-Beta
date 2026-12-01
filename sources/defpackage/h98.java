package defpackage;

import android.view.View;
public final class h98 implements View.OnLongClickListener {
    public final byte a;
    public final ya8 b;

    public h98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                if (ya8Var.v0(true)) {
                    return false;
                }
                hx5 I = hx5.I(ya8Var.z0.w, ya8Var.r0, view);
                I.b(2131232124, ue6.M0(2131748556, null), new e98(ya8Var, (byte) 6), false);
                if (ya8Var.A3 > 0) {
                    z = true;
                }
                I.l(2131231793, ue6.M0(2131748555, null), new e98(ya8Var, (byte) 7), z);
                I.Y(5);
                I.f0 = true;
                I.c0();
                return true;
            default:
                ya8Var.B0.j(ya8Var.v0(false));
                return true;
        }
    }
}
