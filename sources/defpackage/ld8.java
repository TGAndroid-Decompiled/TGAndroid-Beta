package defpackage;

import android.view.View;
public final class ld8 implements View.OnLongClickListener {
    public final byte a;
    public final bf8 b;

    public ld8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                if (bf8Var.p0(true)) {
                    return false;
                }
                q06 I = q06.I(bf8Var.k0.w, bf8Var.c0, view);
                I.b(2131232126, fi6.M0(2131748528, null), new id8(bf8Var, (byte) 6), false);
                if (bf8Var.l3 > 0) {
                    z = true;
                }
                I.l(2131231794, fi6.M0(2131748527, null), new id8(bf8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                bf8Var.m0.j(bf8Var.p0(false));
                return true;
        }
    }
}
