package defpackage;

import android.content.Context;
public final class h24 extends t44 {
    public final k24 j0;

    public h24(k24 k24Var, Context context, f6c f6cVar) {
        super(context, f6cVar, false, false, false, true, 0, null, j6c.u0(j6c.p6, f6cVar), false);
        this.j0 = k24Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        n24 n24Var;
        k24 k24Var = this.j0;
        z14 z14Var = k24Var.b;
        j24 j24Var = k24Var.c;
        o24 o24Var = k24Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (o24Var != null && (n24Var = o24Var.h) != null) {
            if (n24Var.getSelectedCategory() != null) {
                int i4 = z14.s3;
                z14Var.G1(0, 0);
                o24Var.h.P1(null);
            }
            o24Var.h.N1();
            o24Var.b();
        }
        if (j24Var != null) {
            j24Var.D(null);
        }
        while (true) {
            if (i3 < j24Var.H.size()) {
                i2 = j24Var.H.keyAt(i3);
                if (j24Var.H.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = k24Var.n;
            if (f >= 0.0f) {
                paddingTop = z14Var.getPaddingTop();
            } else {
                f = k24Var.b();
                k24Var.n = f;
                paddingTop = z14Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - cm.M(102.0f);
            int i5 = z14.s3;
            z14Var.G1(i2, M);
        }
        return true;
    }
}
