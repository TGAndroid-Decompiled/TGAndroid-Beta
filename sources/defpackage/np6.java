package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class np6 extends yp6 {
    public boolean h0;
    public final xp6 i0;

    public np6(xp6 xp6Var, Context context, int i, long j, krd krdVar, boolean z, boolean z2) {
        super(context, i, j, false, krdVar, false, z, z2);
        this.i0 = xp6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        xp6 xp6Var = this.i0;
        vh7 vh7Var = xp6Var.M0;
        if (vh7Var != null && vh7Var.O3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    sp6 sp6Var = (sp6) arrayList.get(i3);
                    if (sp6Var != null && !zfe.D(sp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                xp6Var.t0 = ((sp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            u4b u4bVar = xp6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            u4bVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
