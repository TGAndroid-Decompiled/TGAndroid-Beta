package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ck6 extends mk6 {
    public boolean h0;
    public final lk6 i0;

    public ck6(lk6 lk6Var, Context context, int i, long j, ule uleVar, boolean z, boolean z2) {
        super(context, i, j, false, uleVar, false, z, z2);
        this.i0 = lk6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        lk6 lk6Var = this.i0;
        dc7 dc7Var = lk6Var.M0;
        if (dc7Var != null && dc7Var.Q3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    gk6 gk6Var = (gk6) arrayList.get(i3);
                    if (gk6Var != null && !faf.D(gk6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                lk6Var.t0 = ((gk6) arrayList.get(0)).a;
            }
            this.h0 = false;
            nva nvaVar = lk6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            nvaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
