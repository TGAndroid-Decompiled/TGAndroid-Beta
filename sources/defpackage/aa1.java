package defpackage;

import android.content.Context;
public final class aa1 extends c91 {
    public final ba1 i0;

    public aa1(ba1 ba1Var, Context context) {
        super(context, 11, c91.d0, 0, c91.e0);
        this.i0 = ba1Var;
    }

    @Override
    public final void c(int i, boolean z) {
        da1 da1Var = (da1) this.i0.f;
        if (!z) {
            da1Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < da1Var.j0.size()) {
                y91 y91Var = (y91) da1Var.j0.get(i3);
                if (y91Var != null && y91Var.a == 11 && y91Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            da1Var.b.l1(new vf(i2, (byte) 3), 0, true);
        } else {
            da1Var.b.u1();
        }
    }
}
