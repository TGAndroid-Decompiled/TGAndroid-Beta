package defpackage;

import android.content.Context;
public final class bb3 extends i71 {
    public final cb3 f0;

    public bb3(cb3 cb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = cb3Var;
    }

    @Override
    public final int b() {
        return 216;
    }

    @Override
    public final void c(int i, boolean z) {
        int i2;
        eb3 eb3Var = (eb3) this.f0.e;
        if (!z) {
            eb3Var.t1();
        } else if (i >= 0 && i < eb3Var.p3.length) {
            int i3 = 0;
            while (true) {
                db3[] db3VarArr = eb3Var.p3;
                i2 = -1;
                if (i3 < db3VarArr.length) {
                    if (db3VarArr[i3].d == i) {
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
                if (i4 < eb3Var.l3.size()) {
                    za3 za3Var = (za3) eb3Var.l3.get(i4);
                    if (za3Var != null && za3Var.a == 2 && za3Var.h == i3) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                } else {
                    break;
                }
            }
            if (i2 >= 0) {
                eb3Var.k1(new se(i2, (byte) 2), 0, true);
            } else {
                eb3Var.t1();
            }
        }
    }

    @Override
    public final int d() {
        return 10;
    }
}
