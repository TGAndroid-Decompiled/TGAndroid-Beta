package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bj6 extends mj6 {
    public boolean e0;
    public final lj6 f0;

    public bj6(lj6 lj6Var, Context context, int i, long j, rxb rxbVar, boolean z, boolean z2) {
        super(context, i, j, false, rxbVar, false, z, z2);
        this.f0 = lj6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.C0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        lj6 lj6Var = this.f0;
        xa7 xa7Var = lj6Var.J0;
        if (xa7Var != null && xa7Var.E3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    gj6 gj6Var = (gj6) arrayList.get(i3);
                    if (gj6Var != null && !klc.D(gj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                lj6Var.q0 = ((gj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            fva fvaVar = lj6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            fvaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
