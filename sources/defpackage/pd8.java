package defpackage;

import android.view.View;
public final class pd8 implements View.OnLongClickListener {
    public final byte a;
    public final ff8 b;

    public pd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                if (ff8Var.p0(true)) {
                    return false;
                }
                t06 I = t06.I(ff8Var.k0.w, ff8Var.c0, view);
                I.b(2131232126, ii6.M0(2131748528, null), new md8(ff8Var, (byte) 6), false);
                if (ff8Var.l3 > 0) {
                    z = true;
                }
                I.l(2131231794, ii6.M0(2131748527, null), new md8(ff8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                ff8Var.m0.j(ff8Var.p0(false));
                return true;
        }
    }
}
