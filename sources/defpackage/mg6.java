package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class mg6 extends xg6 {
    public boolean e0;
    public final wg6 f0;

    public mg6(wg6 wg6Var, Context context, int i, long j, stb stbVar, boolean z, boolean z2) {
        super(context, i, j, false, stbVar, false, z, z2);
        this.f0 = wg6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        wg6 wg6Var = this.f0;
        u87 u87Var = wg6Var.J0;
        if (u87Var != null && u87Var.D3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    rg6 rg6Var = (rg6) arrayList.get(i3);
                    if (rg6Var != null && !mhc.D(rg6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                wg6Var.q0 = ((rg6) arrayList.get(0)).a;
            }
            this.e0 = false;
            ira iraVar = wg6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            iraVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
