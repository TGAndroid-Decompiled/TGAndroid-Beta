package defpackage;

import android.content.Context;
public final class rd3 extends w81 {
    public final sd3 i0;

    public rd3(sd3 sd3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = sd3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        ud3 ud3Var = (ud3) this.i0.e;
        if (!z) {
            ud3Var.u1();
        } else if (i >= 0 && i < ud3Var.r3.length) {
            int i3 = 0;
            while (true) {
                td3[] td3VarArr = ud3Var.r3;
                i2 = -1;
                if (i3 < td3VarArr.length) {
                    if (td3VarArr[i3].d == i) {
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
                if (i4 < ud3Var.n3.size()) {
                    pd3 pd3Var = (pd3) ud3Var.n3.get(i4);
                    if (pd3Var != null && pd3Var.a == 2 && pd3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                ud3Var.l1(new uf(i2, (byte) 3), 0, true);
            } else {
                ud3Var.u1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
