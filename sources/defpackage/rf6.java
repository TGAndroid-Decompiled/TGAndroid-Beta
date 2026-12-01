package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class rf6 extends cg6 {
    public boolean e0;
    public final bg6 f0;

    public rf6(bg6 bg6Var, Context context, int i, long j, ysb ysbVar, boolean z, boolean z2) {
        super(context, i, j, false, ysbVar, false, z, z2);
        this.f0 = bg6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.A0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        bg6 bg6Var = this.f0;
        a87 a87Var = bg6Var.J0;
        if (a87Var != null && a87Var.C3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    wf6 wf6Var = (wf6) arrayList.get(i3);
                    if (wf6Var != null && !ogc.D(wf6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                bg6Var.q0 = ((wf6) arrayList.get(0)).a;
            }
            this.e0 = false;
            rqa rqaVar = bg6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            rqaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
