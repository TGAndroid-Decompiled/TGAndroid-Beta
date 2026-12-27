package defpackage;

import android.content.Context;
public final class u91 extends w81 {
    public final v91 i0;

    public u91(v91 v91Var, Context context) {
        super(context, 11, w81.d0, 0, w81.e0);
        this.i0 = v91Var;
    }

    @Override
    public final void c(int i, boolean z) {
        x91 x91Var = (x91) this.i0.f;
        if (!z) {
            x91Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < x91Var.j0.size()) {
                s91 s91Var = (s91) x91Var.j0.get(i3);
                if (s91Var != null && s91Var.a == 11 && s91Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            x91Var.b.l1(new uf(i2, (byte) 3), 0, true);
        } else {
            x91Var.b.u1();
        }
    }
}
