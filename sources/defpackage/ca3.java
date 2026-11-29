package defpackage;

import android.content.Context;
public final class ca3 extends z61 {
    public final da3 f0;

    public ca3(da3 da3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = da3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        fa3 fa3Var = (fa3) this.f0.e;
        if (!z) {
            fa3Var.o1();
        } else if (i >= 0 && i < fa3Var.o3.length) {
            int i3 = 0;
            while (true) {
                ea3[] ea3VarArr = fa3Var.o3;
                i2 = -1;
                if (i3 < ea3VarArr.length) {
                    if (ea3VarArr[i3].d == i) {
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
                if (i4 < fa3Var.k3.size()) {
                    aa3 aa3Var = (aa3) fa3Var.k3.get(i4);
                    if (aa3Var != null && aa3Var.a == 2 && aa3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                fa3Var.h1(new ye(i2, (byte) 2), 0, true);
            } else {
                fa3Var.o1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
