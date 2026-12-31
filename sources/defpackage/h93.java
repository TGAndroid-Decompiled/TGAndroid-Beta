package defpackage;

import android.content.Context;
public final class h93 extends h71 {
    public final i93 i0;

    public h93(i93 i93Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = i93Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        k93 k93Var = (k93) this.i0.e;
        if (!z) {
            k93Var.u1();
        } else if (i >= 0 && i < k93Var.r3.length) {
            int i3 = 0;
            while (true) {
                j93[] j93VarArr = k93Var.r3;
                i2 = -1;
                if (i3 < j93VarArr.length) {
                    if (j93VarArr[i3].d == i) {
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
                if (i4 < k93Var.n3.size()) {
                    f93 f93Var = (f93) k93Var.n3.get(i4);
                    if (f93Var != null && f93Var.a == 2 && f93Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                k93Var.l1(new zf(i2, (byte) 3), 0, true);
            } else {
                k93Var.u1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
