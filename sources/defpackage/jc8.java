package defpackage;

import android.view.View;
public final class jc8 implements View.OnLongClickListener {
    public final byte a;
    public final zd8 b;

    public jc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                if (zd8Var.p0(true)) {
                    return false;
                }
                uz5 I = uz5.I(zd8Var.j0.w, zd8Var.b0, view);
                I.b(2131232126, jh6.M0(2131748537, null), new gc8(zd8Var, (byte) 6), false);
                if (zd8Var.k3 > 0) {
                    z = true;
                }
                I.l(2131231794, jh6.M0(2131748536, null), new gc8(zd8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                zd8Var.l0.j(zd8Var.p0(false));
                return true;
        }
    }
}
