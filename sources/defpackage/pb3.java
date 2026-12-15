package defpackage;

import android.content.Context;
public final class pb3 extends l71 {
    public final qb3 f0;

    public pb3(qb3 qb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = qb3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        sb3 sb3Var = (sb3) this.f0.e;
        if (!z) {
            sb3Var.t1();
        } else if (i >= 0 && i < sb3Var.p3.length) {
            int i3 = 0;
            while (true) {
                rb3[] rb3VarArr = sb3Var.p3;
                i2 = -1;
                if (i3 < rb3VarArr.length) {
                    if (rb3VarArr[i3].d == i) {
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
                if (i4 < sb3Var.l3.size()) {
                    nb3 nb3Var = (nb3) sb3Var.l3.get(i4);
                    if (nb3Var != null && nb3Var.a == 2 && nb3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                sb3Var.k1(new te(i2, (byte) 2), 0, true);
            } else {
                sb3Var.t1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
