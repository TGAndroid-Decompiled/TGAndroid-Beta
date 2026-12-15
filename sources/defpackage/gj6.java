package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class gj6 extends rj6 {
    public boolean e0;
    public final qj6 f0;

    public gj6(qj6 qj6Var, Context context, int i, long j, cyb cybVar, boolean z, boolean z2) {
        super(context, i, j, false, cybVar, false, z, z2);
        this.f0 = qj6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.C0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        qj6 qj6Var = this.f0;
        db7 db7Var = qj6Var.J0;
        if (db7Var != null && db7Var.E3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    lj6 lj6Var = (lj6) arrayList.get(i3);
                    if (lj6Var != null && !wlc.D(lj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                qj6Var.q0 = ((lj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            lva lvaVar = qj6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            lvaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
