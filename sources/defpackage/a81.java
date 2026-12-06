package defpackage;

import android.content.Context;
public final class a81 extends d71 {
    public final b81 f0;

    public a81(b81 b81Var, Context context) {
        super(context, 11, d71.a0, 0, d71.b0);
        this.f0 = b81Var;
    }

    @Override
    public final void c(int i, boolean z) {
        d81 d81Var = (d81) this.f0.f;
        if (!z) {
            d81Var.b.t1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < d81Var.g0.size()) {
                z71 z71Var = (z71) d81Var.g0.get(i3);
                if (z71Var != null && z71Var.a == 11 && z71Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            d81Var.b.k1(new me(i2, (byte) 2), 0, true);
        } else {
            d81Var.b.t1();
        }
    }
}
