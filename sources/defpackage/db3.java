package defpackage;

import android.content.Context;
public final class db3 extends i71 {
    public final eb3 f0;

    public db3(eb3 eb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = eb3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        gb3 gb3Var = (gb3) this.f0.e;
        if (!z) {
            gb3Var.t1();
        } else if (i >= 0 && i < gb3Var.p3.length) {
            int i3 = 0;
            while (true) {
                fb3[] fb3VarArr = gb3Var.p3;
                i2 = -1;
                if (i3 < fb3VarArr.length) {
                    if (fb3VarArr[i3].d == i) {
                        break;
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            int i4 = 0;
            while (true) {
                if (i4 < gb3Var.l3.size()) {
                    bb3 bb3Var = (bb3) gb3Var.l3.get(i4);
                    if (bb3Var != null && bb3Var.a == 2 && bb3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                gb3Var.k1(new te(i2, (byte) 2), 0, true);
            } else {
                gb3Var.t1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
