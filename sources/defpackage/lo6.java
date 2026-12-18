package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class lo6 extends wo6 {
    public boolean h0;
    public final vo6 i0;

    public lo6(vo6 vo6Var, Context context, int i, long j, f6c f6cVar, boolean z, boolean z2) {
        super(context, i, j, false, f6cVar, false, z, z2);
        this.i0 = vo6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        vo6 vo6Var = this.i0;
        ug7 ug7Var = vo6Var.M0;
        if (ug7Var != null && ug7Var.H3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qo6 qo6Var = (qo6) arrayList.get(i3);
                    if (qo6Var != null && !muc.D(qo6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                vo6Var.t0 = ((qo6) arrayList.get(0)).a;
            }
            this.h0 = false;
            g3b g3bVar = vo6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            g3bVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
