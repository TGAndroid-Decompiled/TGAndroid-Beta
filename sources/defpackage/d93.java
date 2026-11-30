package defpackage;

import android.content.Context;
public final class d93 extends a61 {
    public final e93 f0;

    public d93(e93 e93Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = e93Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        g93 g93Var = (g93) this.f0.e;
        if (!z) {
            g93Var.p1();
        } else if (i >= 0 && i < g93Var.o3.length) {
            int i3 = 0;
            while (true) {
                f93[] f93VarArr = g93Var.o3;
                i2 = -1;
                if (i3 < f93VarArr.length) {
                    if (f93VarArr[i3].d == i) {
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
                if (i4 < g93Var.k3.size()) {
                    b93 b93Var = (b93) g93Var.k3.get(i4);
                    if (b93Var != null && b93Var.a == 2 && b93Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                g93Var.i1(new xd(i2, (byte) 2), 0, true);
            } else {
                g93Var.p1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
