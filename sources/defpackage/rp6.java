package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rp6 extends cq6 {
    public boolean h0;
    public final bq6 i0;

    public rp6(bq6 bq6Var, Context context, int i, long j, z6c z6cVar, boolean z, boolean z2) {
        super(context, i, j, false, z6cVar, false, z, z2);
        this.i0 = bq6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        bq6 bq6Var = this.i0;
        qh7 qh7Var = bq6Var.M0;
        if (qh7Var != null && qh7Var.O3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    wp6 wp6Var = (wp6) arrayList.get(i3);
                    if (wp6Var != null && !lvc.D(wp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                bq6Var.t0 = ((wp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            c4b c4bVar = bq6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            c4bVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
