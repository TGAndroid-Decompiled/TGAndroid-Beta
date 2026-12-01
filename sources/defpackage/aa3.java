package defpackage;

import android.content.Context;
public final class aa3 extends l61 {
    public final ba3 f0;

    public aa3(ba3 ba3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = ba3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        da3 da3Var = (da3) this.f0.e;
        if (!z) {
            da3Var.s1();
        } else if (i >= 0 && i < da3Var.o3.length) {
            int i3 = 0;
            while (true) {
                ca3[] ca3VarArr = da3Var.o3;
                i2 = -1;
                if (i3 < ca3VarArr.length) {
                    if (ca3VarArr[i3].d == i) {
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
                if (i4 < da3Var.k3.size()) {
                    y93 y93Var = (y93) da3Var.k3.get(i4);
                    if (y93Var != null && y93Var.a == 2 && y93Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                da3Var.j1(new xd(i2, (byte) 2), 0, true);
            } else {
                da3Var.s1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
