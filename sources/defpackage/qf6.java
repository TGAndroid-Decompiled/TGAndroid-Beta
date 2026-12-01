package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class qf6 extends bg6 {
    public boolean e0;
    public final ag6 f0;

    public qf6(ag6 ag6Var, Context context, int i, long j, atb atbVar, boolean z, boolean z2) {
        super(context, i, j, false, atbVar, false, z, z2);
        this.f0 = ag6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        ag6 ag6Var = this.f0;
        z77 z77Var = ag6Var.J0;
        if (z77Var != null && z77Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vf6 vf6Var = (vf6) arrayList.get(i3);
                    if (vf6Var != null && !rgc.D(vf6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                ag6Var.q0 = ((vf6) arrayList.get(0)).a;
            }
            this.e0 = false;
            sqa sqaVar = ag6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            sqaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
