package defpackage;

import android.view.View;
public final class ff8 implements View.OnLongClickListener {
    public final byte a;
    public final vg8 b;

    public ff8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                if (vg8Var.p0(true)) {
                    return false;
                }
                g16 I = g16.I(vg8Var.k0.w, vg8Var.c0, view);
                I.b(2131232130, wi6.M0(2131748479, null), new cf8(vg8Var, (byte) 6), false);
                if (vg8Var.l3 > 0) {
                    z = true;
                }
                I.l(2131231798, wi6.M0(2131748478, null), new cf8(vg8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                vg8Var.m0.j(vg8Var.p0(false));
                return true;
        }
    }
}
