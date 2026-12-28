package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class hj6 extends rj6 {
    public boolean h0;
    public final qj6 i0;

    public hj6(qj6 qj6Var, Context context, int i, long j, wie wieVar, boolean z, boolean z2) {
        super(context, i, j, false, wieVar, false, z, z2);
        this.i0 = qj6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        qj6 qj6Var = this.i0;
        xa7 xa7Var = qj6Var.M0;
        if (xa7Var != null && xa7Var.P3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    lj6 lj6Var = (lj6) arrayList.get(i3);
                    if (lj6Var != null && !n6f.D(lj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                qj6Var.t0 = ((lj6) arrayList.get(0)).a;
            }
            this.h0 = false;
            tta ttaVar = qj6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            ttaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
