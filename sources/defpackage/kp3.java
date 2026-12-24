package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class kp3 implements cl, nz4 {
    public final gq3 a;

    public kp3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        gq3 gq3Var = this.a;
        ArrayList arrayList = gq3Var.N2;
        gq3Var.P2 = i;
        gq3Var.Q2 = i2;
        gq3Var.R2 = false;
        if (gq3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(dt7.a(((Long) gq3Var.N2.get(i3)).longValue(), 0L));
            }
            gq3Var.H2.t(gq3Var, arrayList2, gq3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    public final void a(nq4 nq4Var) {
        gq3 gq3Var = this.a;
        if (!gq3Var.v3) {
            return;
        }
        np3 np3Var = gq3Var.G0;
        if (np3Var != null) {
            np3Var.G0.remove(nq4Var);
            np3 np3Var2 = gq3Var.G0;
            String obj = gq3Var.n0.getSearchField().getText().toString();
            View currentView = np3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !np3Var2.k0;
            if (!TextUtils.isEmpty(np3Var2.Q0)) {
                z = z2;
            }
            np3Var2.Q0 = obj;
            np3Var2.P(currentView, np3Var2.getCurrentPosition(), obj, z);
        }
        gq3Var.B5(true, null, null, false, true);
        gq3Var.c0.a.l(gq3Var.b0.r);
    }
}
