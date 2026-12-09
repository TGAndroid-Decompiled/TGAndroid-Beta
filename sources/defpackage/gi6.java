package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class gi6 extends ri6 {
    public boolean e0;
    public final qi6 f0;

    public gi6(qi6 qi6Var, Context context, int i, long j, iwb iwbVar, boolean z, boolean z2) {
        super(context, i, j, false, iwbVar, false, z, z2);
        this.f0 = qi6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        qi6 qi6Var = this.f0;
        pa7 pa7Var = qi6Var.J0;
        if (pa7Var != null && pa7Var.D3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    li6 li6Var = (li6) arrayList.get(i3);
                    if (li6Var != null && !bkc.D(li6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                qi6Var.q0 = ((li6) arrayList.get(0)).a;
            }
            this.e0 = false;
            eua euaVar = qi6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            euaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
