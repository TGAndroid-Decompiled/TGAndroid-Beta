package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class te6 extends ef6 {
    public boolean e0;
    public final df6 f0;

    public te6(df6 df6Var, Context context, int i, long j, trb trbVar, boolean z, boolean z2) {
        super(context, i, j, false, trbVar, false, z, z2);
        this.f0 = df6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.A0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        df6 df6Var = this.f0;
        a77 a77Var = df6Var.J0;
        if (a77Var != null && a77Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ye6 ye6Var = (ye6) arrayList.get(i3);
                    if (ye6Var != null && !jfc.D(ye6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                df6Var.q0 = ((ye6) arrayList.get(0)).a;
            }
            this.e0 = false;
            kpa kpaVar = df6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            kpaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
