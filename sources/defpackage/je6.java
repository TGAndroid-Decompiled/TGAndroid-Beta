package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class je6 extends ue6 {
    public boolean e0;
    public final te6 f0;

    public je6(te6 te6Var, Context context, int i, long j, wqb wqbVar, boolean z, boolean z2) {
        super(context, i, j, false, wqbVar, false, z, z2);
        this.f0 = te6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        te6 te6Var = this.f0;
        s67 s67Var = te6Var.J0;
        if (s67Var != null && s67Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    oe6 oe6Var = (oe6) arrayList.get(i3);
                    if (oe6Var != null && !nec.D(oe6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                te6Var.q0 = ((oe6) arrayList.get(0)).a;
            }
            this.e0 = false;
            moa moaVar = te6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            moaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
