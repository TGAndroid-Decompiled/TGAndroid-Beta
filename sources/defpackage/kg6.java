package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class kg6 extends vg6 {
    public boolean e0;
    public final ug6 f0;

    public kg6(ug6 ug6Var, Context context, int i, long j, rtb rtbVar, boolean z, boolean z2) {
        super(context, i, j, false, rtbVar, false, z, z2);
        this.f0 = ug6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        ug6 ug6Var = this.f0;
        s87 s87Var = ug6Var.J0;
        if (s87Var != null && s87Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    pg6 pg6Var = (pg6) arrayList.get(i3);
                    if (pg6Var != null && !lhc.D(pg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                ug6Var.q0 = ((pg6) arrayList.get(0)).a;
            }
            this.e0 = false;
            hra hraVar = ug6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            hraVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
