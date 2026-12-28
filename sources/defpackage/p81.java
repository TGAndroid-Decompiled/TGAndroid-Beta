package defpackage;

import android.content.Context;
public final class p81 extends s71 {
    public final q81 i0;

    public p81(q81 q81Var, Context context) {
        super(context, 11, s71.d0, 0, s71.e0);
        this.i0 = q81Var;
    }

    @Override
    public final void c(int i, boolean z) {
        s81 s81Var = (s81) this.i0.f;
        if (!z) {
            s81Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < s81Var.j0.size()) {
                n81 n81Var = (n81) s81Var.j0.get(i3);
                if (n81Var != null && n81Var.a == 11 && n81Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            s81Var.b.l1(new xf(i2, (byte) 3), 0, true);
        } else {
            s81Var.b.u1();
        }
    }
}
