package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class sj6 extends dk6 {
    public boolean e0;
    public final ck6 f0;

    public sj6(ck6 ck6Var, Context context, int i, long j, k0c k0cVar, boolean z, boolean z2) {
        super(context, i, j, false, k0cVar, false, z, z2);
        this.f0 = ck6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.C0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        ck6 ck6Var = this.f0;
        fc7 fc7Var = ck6Var.J0;
        if (fc7Var != null && fc7Var.M3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xj6 xj6Var = (xj6) arrayList.get(i3);
                    if (xj6Var != null && !moc.D(xj6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                ck6Var.q0 = ((xj6) arrayList.get(0)).a;
            }
            this.e0 = false;
            kxa kxaVar = ck6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            kxaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
