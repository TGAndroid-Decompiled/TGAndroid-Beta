package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class lg6 extends wg6 {
    public boolean e0;
    public final vg6 f0;

    public lg6(vg6 vg6Var, Context context, int i, long j, stb stbVar, boolean z, boolean z2) {
        super(context, i, j, false, stbVar, false, z, z2);
        this.f0 = vg6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        vg6 vg6Var = this.f0;
        t87 t87Var = vg6Var.J0;
        if (t87Var != null && t87Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qg6 qg6Var = (qg6) arrayList.get(i3);
                    if (qg6Var != null && !mhc.D(qg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                vg6Var.q0 = ((qg6) arrayList.get(0)).a;
            }
            this.e0 = false;
            ira iraVar = vg6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            iraVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
