package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ej6 extends pj6 {
    public boolean e0;
    public final oj6 f0;

    public ej6(oj6 oj6Var, Context context, int i, long j, ayb aybVar, boolean z, boolean z2) {
        super(context, i, j, false, aybVar, false, z, z2);
        this.f0 = oj6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.C0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        oj6 oj6Var = this.f0;
        bb7 bb7Var = oj6Var.J0;
        if (bb7Var != null && bb7Var.E3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    jj6 jj6Var = (jj6) arrayList.get(i3);
                    if (jj6Var != null && !tlc.D(jj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                oj6Var.q0 = ((jj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            jva jvaVar = oj6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            jvaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
