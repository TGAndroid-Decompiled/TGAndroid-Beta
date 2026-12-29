package defpackage;

import android.content.Context;
public final class va3 extends t71 {
    public final wa3 i0;

    public va3(wa3 wa3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = wa3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        ya3 ya3Var = (ya3) this.i0.e;
        if (!z) {
            ya3Var.u1();
        } else if (i >= 0 && i < ya3Var.r3.length) {
            int i3 = 0;
            while (true) {
                xa3[] xa3VarArr = ya3Var.r3;
                i2 = -1;
                if (i3 < xa3VarArr.length) {
                    if (xa3VarArr[i3].d == i) {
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
                if (i4 < ya3Var.n3.size()) {
                    ta3 ta3Var = (ta3) ya3Var.n3.get(i4);
                    if (ta3Var != null && ta3Var.a == 2 && ta3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                ya3Var.l1(new xf(i2, (byte) 3), 0, true);
            } else {
                ya3Var.u1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
