package defpackage;

import android.content.Context;
public final class q81 extends t71 {
    public final r81 i0;

    public q81(r81 r81Var, Context context) {
        super(context, 11, t71.d0, 0, t71.e0);
        this.i0 = r81Var;
    }

    @Override
    public final void c(int i, boolean z) {
        t81 t81Var = (t81) this.i0.f;
        if (!z) {
            t81Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < t81Var.j0.size()) {
                o81 o81Var = (o81) t81Var.j0.get(i3);
                if (o81Var != null && o81Var.a == 11 && o81Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            t81Var.b.l1(new xf(i2, (byte) 3), 0, true);
        } else {
            t81Var.b.u1();
        }
    }
}
