package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class fi6 extends qi6 {
    public boolean e0;
    public final pi6 f0;

    public fi6(pi6 pi6Var, Context context, int i, long j, ewb ewbVar, boolean z, boolean z2) {
        super(context, i, j, false, ewbVar, false, z, z2);
        this.f0 = pi6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.C0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        pi6 pi6Var = this.f0;
        ca7 ca7Var = pi6Var.J0;
        if (ca7Var != null && ca7Var.D3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ki6 ki6Var = (ki6) arrayList.get(i3);
                    if (ki6Var != null && !rjc.D(ki6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                pi6Var.q0 = ((ki6) arrayList.get(0)).a;
            }
            this.e0 = false;
            xta xtaVar = pi6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            xtaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
