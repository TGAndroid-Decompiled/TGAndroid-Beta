package defpackage;

import android.view.View;
public final class ul8 implements View.OnLongClickListener {
    public final byte a;
    public final jn8 b;

    public ul8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                if (jn8Var.p0(true)) {
                    return false;
                }
                g76 I = g76.I(jn8Var.n0.w, jn8Var.f0, view);
                I.b(2131232131, xo6.M0(2131748446, null), new rl8(jn8Var, (byte) 6), false);
                if (jn8Var.o3 > 0) {
                    z = true;
                }
                I.l(2131231799, xo6.M0(2131748445, null), new rl8(jn8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                jn8Var.p0.j(jn8Var.p0(false));
                return true;
        }
    }
}
