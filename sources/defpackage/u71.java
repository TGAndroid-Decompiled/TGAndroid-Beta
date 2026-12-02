package defpackage;

import android.content.Context;
public final class u71 extends x61 {
    public final v71 f0;

    public u71(v71 v71Var, Context context) {
        super(context, 11, x61.a0, 0, x61.b0);
        this.f0 = v71Var;
    }

    @Override
    public final void c(int i, boolean z) {
        x71 x71Var = (x71) this.f0.f;
        if (!z) {
            x71Var.b.t1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < x71Var.g0.size()) {
                t71 t71Var = (t71) x71Var.g0.get(i3);
                if (t71Var != null && t71Var.a == 11 && t71Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            x71Var.b.k1(new fe(i2, (byte) 2), 0, true);
        } else {
            x71Var.b.t1();
        }
    }
}
