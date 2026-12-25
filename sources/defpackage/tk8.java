package defpackage;

import android.view.View;
public final class tk8 implements View.OnLongClickListener {
    public final byte a;
    public final jm8 b;

    public tk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                if (jm8Var.p0(true)) {
                    return false;
                }
                d76 I = d76.I(jm8Var.n0.w, jm8Var.f0, view);
                I.b(2131232131, uo6.M0(2131748449, null), new qk8(jm8Var, (byte) 6), false);
                if (jm8Var.o3 > 0) {
                    z = true;
                }
                I.l(2131231799, uo6.M0(2131748448, null), new qk8(jm8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                jm8Var.p0.j(jm8Var.p0(false));
                return true;
        }
    }
}
