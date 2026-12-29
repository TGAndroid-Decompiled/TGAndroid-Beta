package defpackage;

import android.view.View;
public final class ef8 implements View.OnLongClickListener {
    public final byte a;
    public final tg8 b;

    public ef8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                if (tg8Var.p0(true)) {
                    return false;
                }
                h16 I = h16.I(tg8Var.n0.w, tg8Var.f0, view);
                I.b(2131232131, fj6.M0(2131748446, null), new bf8(tg8Var, (byte) 6), false);
                if (tg8Var.o3 > 0) {
                    z = true;
                }
                I.l(2131231799, fj6.M0(2131748445, null), new bf8(tg8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                tg8Var.p0.j(tg8Var.p0(false));
                return true;
        }
    }
}
