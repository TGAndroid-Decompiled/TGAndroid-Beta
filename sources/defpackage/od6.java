package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class od6 extends zd6 {
    public boolean e0;
    public final yd6 f0;

    public od6(yd6 yd6Var, Context context, int i, long j, kqb kqbVar, boolean z, boolean z2) {
        super(context, i, j, false, kqbVar, false, z, z2);
        this.f0 = yd6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.A0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        yd6 yd6Var = this.f0;
        y57 y57Var = yd6Var.J0;
        if (y57Var != null && y57Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    td6 td6Var = (td6) arrayList.get(i3);
                    if (td6Var != null && !cec.D(td6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                yd6Var.q0 = ((td6) arrayList.get(0)).a;
            }
            this.e0 = false;
            doa doaVar = yd6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            doaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
