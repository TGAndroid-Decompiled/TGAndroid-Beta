package defpackage;

import android.view.View;
public final class od8 implements View.OnLongClickListener {
    public final byte a;
    public final ef8 b;

    public od8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                if (ef8Var.p0(true)) {
                    return false;
                }
                s06 I = s06.I(ef8Var.k0.w, ef8Var.c0, view);
                I.b(2131232126, hi6.M0(2131748528, null), new ld8(ef8Var, (byte) 6), false);
                if (ef8Var.l3 > 0) {
                    z = true;
                }
                I.l(2131231794, hi6.M0(2131748527, null), new ld8(ef8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                ef8Var.m0.j(ef8Var.p0(false));
                return true;
        }
    }
}
