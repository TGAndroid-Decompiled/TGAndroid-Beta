package defpackage;

import android.content.Context;
public final class g93 extends a61 {
    public final h93 f0;

    public g93(h93 h93Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = h93Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        j93 j93Var = (j93) this.f0.e;
        if (!z) {
            j93Var.p1();
        } else if (i >= 0 && i < j93Var.o3.length) {
            int i3 = 0;
            while (true) {
                i93[] i93VarArr = j93Var.o3;
                i2 = -1;
                if (i3 < i93VarArr.length) {
                    if (i93VarArr[i3].d == i) {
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
                if (i4 < j93Var.k3.size()) {
                    e93 e93Var = (e93) j93Var.k3.get(i4);
                    if (e93Var != null && e93Var.a == 2 && e93Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                j93Var.i1(new yd(i2, (byte) 2), 0, true);
            } else {
                j93Var.p1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
