package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class up6 extends fq6 {
    public boolean h0;
    public final eq6 i0;

    public up6(eq6 eq6Var, Context context, int i, long j, h8c h8cVar, boolean z, boolean z2) {
        super(context, i, j, false, h8cVar, false, z, z2);
        this.i0 = eq6Var;
        this.h0 = true;
    }

    @Override
    public final void J() {
        this.i0.J0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        eq6 eq6Var = this.i0;
        fi7 fi7Var = eq6Var.M0;
        if (fi7Var != null && fi7Var.O3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    zp6 zp6Var = (zp6) arrayList.get(i3);
                    if (zp6Var != null && !uwc.D(zp6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.h0 && i == 1) {
                eq6Var.t0 = ((zp6) arrayList.get(0)).a;
            }
            this.h0 = false;
            c5b c5bVar = eq6Var.Z;
            if (i != 1) {
                i2 = 8;
            }
            c5bVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
