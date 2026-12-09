package defpackage;

import android.view.View;
public final class sc8 implements View.OnLongClickListener {
    public final byte a;
    public final ie8 b;

    public sc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                if (ie8Var.p0(true)) {
                    return false;
                }
                wz5 I = wz5.I(ie8Var.j0.w, ie8Var.b0, view);
                I.b(2131232126, kh6.M0(2131748545, null), new pc8(ie8Var, (byte) 6), false);
                if (ie8Var.k3 > 0) {
                    z = true;
                }
                I.l(2131231794, kh6.M0(2131748544, null), new pc8(ie8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                ie8Var.l0.j(ie8Var.p0(false));
                return true;
        }
    }
}
