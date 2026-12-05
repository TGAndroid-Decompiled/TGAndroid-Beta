package defpackage;

import android.view.View;
public final class gb8 implements View.OnLongClickListener {
    public final byte a;
    public final wc8 b;

    public gb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                if (wc8Var.x0(true)) {
                    return false;
                }
                ny5 I = ny5.I(wc8Var.D0.w, wc8Var.v0, view);
                I.b(2131232124, ag6.M0(2131748553, null), new db8(wc8Var, (byte) 6), false);
                if (wc8Var.E3 > 0) {
                    z = true;
                }
                I.l(2131231793, ag6.M0(2131748552, null), new db8(wc8Var, (byte) 7), z);
                I.Y(5);
                I.k0 = true;
                I.c0();
                return true;
            default:
                wc8Var.F0.j(wc8Var.x0(false));
                return true;
        }
    }
}
