package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class dp3 implements bl, hz4 {
    public final zp3 a;

    public dp3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        zp3 zp3Var = this.a;
        ArrayList arrayList = zp3Var.N2;
        zp3Var.P2 = i;
        zp3Var.Q2 = i2;
        zp3Var.R2 = false;
        if (zp3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(zs7.a(((Long) zp3Var.N2.get(i3)).longValue(), 0L));
            }
            zp3Var.H2.s(zp3Var, arrayList2, zp3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    public final void a(eq4 eq4Var) {
        zp3 zp3Var = this.a;
        if (!zp3Var.v3) {
            return;
        }
        gp3 gp3Var = zp3Var.G0;
        if (gp3Var != null) {
            gp3Var.G0.remove(eq4Var);
            gp3 gp3Var2 = zp3Var.G0;
            String obj = zp3Var.n0.getSearchField().getText().toString();
            View currentView = gp3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !gp3Var2.k0;
            if (!TextUtils.isEmpty(gp3Var2.Q0)) {
                z = z2;
            }
            gp3Var2.Q0 = obj;
            gp3Var2.P(currentView, gp3Var2.getCurrentPosition(), obj, z);
        }
        zp3Var.B5(true, null, null, false, true);
        zp3Var.c0.a.l(zp3Var.b0.r);
    }
}
