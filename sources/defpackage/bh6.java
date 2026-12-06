package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bh6 extends mh6 {
    public boolean e0;
    public final lh6 f0;

    public bh6(lh6 lh6Var, Context context, int i, long j, nvb nvbVar, boolean z, boolean z2) {
        super(context, i, j, false, nvbVar, false, z, z2);
        this.f0 = lh6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        lh6 lh6Var = this.f0;
        k97 k97Var = lh6Var.J0;
        if (k97Var != null && k97Var.D3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    gh6 gh6Var = (gh6) arrayList.get(i3);
                    if (gh6Var != null && !ijc.D(gh6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                lh6Var.q0 = ((gh6) arrayList.get(0)).a;
            }
            this.e0 = false;
            hta htaVar = lh6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            htaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
