package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ng6 extends wg6 {
    public boolean h0;
    public final vg6 i0;

    public ng6(vg6 vg6Var, Context context, int i, long j, wue wueVar, boolean z, boolean z2) {
        super(context, i, j, false, wueVar, false, z, z2);
        this.i0 = vg6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        vg6 vg6Var = this.i0;
        z77 z77Var = vg6Var.M0;
        if (z77Var != null && z77Var.Q3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qg6 qg6Var = (qg6) arrayList.get(i3);
                    if (qg6Var != null && !iif.D(qg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                vg6Var.t0 = ((qg6) arrayList.get(0)).a;
            }
            this.h0 = false;
            woa woaVar = vg6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            woaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
