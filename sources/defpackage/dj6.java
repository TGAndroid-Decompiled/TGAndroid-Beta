package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class dj6 extends oj6 {
    public boolean e0;
    public final nj6 f0;

    public dj6(nj6 nj6Var, Context context, int i, long j, yxb yxbVar, boolean z, boolean z2) {
        super(context, i, j, false, yxbVar, false, z, z2);
        this.f0 = nj6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.C0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        nj6 nj6Var = this.f0;
        ab7 ab7Var = nj6Var.J0;
        if (ab7Var != null && ab7Var.E3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ij6 ij6Var = (ij6) arrayList.get(i3);
                    if (ij6Var != null && !rlc.D(ij6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                nj6Var.q0 = ((ij6) arrayList.get(0)).a;
            }
            this.e0 = false;
            iva ivaVar = nj6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            ivaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
