package defpackage;

import android.view.View;
public final class rd8 implements View.OnLongClickListener {
    public final byte a;
    public final hf8 b;

    public rd8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                if (hf8Var.p0(true)) {
                    return false;
                }
                v06 I = v06.I(hf8Var.k0.w, hf8Var.c0, view);
                I.b(2131232126, ki6.M0(2131748528, null), new od8(hf8Var, (byte) 6), false);
                if (hf8Var.l3 > 0) {
                    z = true;
                }
                I.l(2131231794, ki6.M0(2131748527, null), new od8(hf8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                hf8Var.m0.j(hf8Var.p0(false));
                return true;
        }
    }
}
