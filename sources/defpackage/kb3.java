package defpackage;

import android.content.Context;
public final class kb3 extends i71 {
    public final lb3 f0;

    public kb3(lb3 lb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = lb3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        nb3 nb3Var = (nb3) this.f0.e;
        if (!z) {
            nb3Var.u1();
        } else if (i >= 0 && i < nb3Var.o3.length) {
            int i3 = 0;
            while (true) {
                mb3[] mb3VarArr = nb3Var.o3;
                i2 = -1;
                if (i3 < mb3VarArr.length) {
                    if (mb3VarArr[i3].d == i) {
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
                if (i4 < nb3Var.k3.size()) {
                    ib3 ib3Var = (ib3) nb3Var.k3.get(i4);
                    if (ib3Var != null && ib3Var.a == 2 && ib3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                nb3Var.l1(new te(i2, (byte) 3), 0, true);
            } else {
                nb3Var.u1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
