package defpackage;

import android.view.View;
public final class pl8 implements View.OnLongClickListener {
    public final byte a;
    public final fn8 b;

    public pl8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        boolean z = false;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                if (fn8Var.p0(true)) {
                    return false;
                }
                y66 I = y66.I(fn8Var.n0.w, fn8Var.f0, view);
                I.b(2131232131, qo6.M0(2131748449, null), new ml8(fn8Var, (byte) 6), false);
                if (fn8Var.o3 > 0) {
                    z = true;
                }
                I.l(2131231799, qo6.M0(2131748448, null), new ml8(fn8Var, (byte) 7), z);
                I.Y(5);
                I.l0 = true;
                I.c0();
                return true;
            default:
                fn8Var.p0.j(fn8Var.p0(false));
                return true;
        }
    }
}
