package defpackage;

import android.content.Context;
public final class kz3 extends v14 {
    public final nz3 g0;

    public kz3(nz3 nz3Var, Context context, rxb rxbVar) {
        super(context, rxbVar, false, false, false, true, 0, null, vxb.u0(vxb.p6, rxbVar), false);
        this.g0 = nz3Var;
    }

    @Override
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        qz3 qz3Var;
        nz3 nz3Var = this.g0;
        dz3 dz3Var = nz3Var.b;
        mz3 mz3Var = nz3Var.c;
        rz3 rz3Var = nz3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (rz3Var != null && (qz3Var = rz3Var.h) != null) {
            if (qz3Var.getSelectedCategory() != null) {
                int i4 = dz3.r3;
                dz3Var.G1(0, 0);
                rz3Var.h.P1(null);
            }
            rz3Var.h.N1();
            rz3Var.b();
        }
        if (mz3Var != null) {
            mz3Var.D(null);
        }
        while (true) {
            if (i3 < mz3Var.E.size()) {
                i2 = mz3Var.E.keyAt(i3);
                if (mz3Var.E.valueAt(i3) == i) {
                    break;
                }
                i3++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            float f = nz3Var.n;
            if (f >= 0.0f) {
                paddingTop = dz3Var.getPaddingTop();
            } else {
                f = nz3Var.b();
                nz3Var.n = f;
                paddingTop = dz3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - bm.M(102.0f);
            int i5 = dz3.r3;
            dz3Var.G1(i2, M);
        }
        return true;
    }
}
