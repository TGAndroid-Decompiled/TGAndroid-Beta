package defpackage;

import android.content.Context;
public final class ta3 extends x61 {
    public final ua3 f0;

    public ta3(ua3 ua3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = ua3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        wa3 wa3Var = (wa3) this.f0.e;
        if (!z) {
            wa3Var.t1();
        } else if (i >= 0 && i < wa3Var.o3.length) {
            int i3 = 0;
            while (true) {
                va3[] va3VarArr = wa3Var.o3;
                i2 = -1;
                if (i3 < va3VarArr.length) {
                    if (va3VarArr[i3].d == i) {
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
                if (i4 < wa3Var.k3.size()) {
                    ra3 ra3Var = (ra3) wa3Var.k3.get(i4);
                    if (ra3Var != null && ra3Var.a == 2 && ra3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                wa3Var.k1(new fe(i2, (byte) 2), 0, true);
            } else {
                wa3Var.t1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
