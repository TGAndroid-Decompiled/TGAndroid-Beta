package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ck3 implements gj, os4 {
    public final yk3 a;

    public ck3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    public final void a(qj4 qj4Var) {
        yk3 yk3Var = this.a;
        if (!yk3Var.s3) {
            return;
        }
        fk3 fk3Var = yk3Var.D0;
        if (fk3Var != null) {
            fk3Var.D0.remove(qj4Var);
            fk3 fk3Var2 = yk3Var.D0;
            String obj = yk3Var.k0.getSearchField().getText().toString();
            View currentView = fk3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !fk3Var2.h0;
            if (!TextUtils.isEmpty(fk3Var2.N0)) {
                z = z2;
            }
            fk3Var2.N0 = obj;
            fk3Var2.P(currentView, fk3Var2.getCurrentPosition(), obj, z);
        }
        yk3Var.s5(true, null, null, false, true);
        yk3Var.Z.a.l(yk3Var.Y.r);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        yk3 yk3Var = this.a;
        ArrayList arrayList = yk3Var.K2;
        yk3Var.M2 = i;
        yk3Var.N2 = i2;
        yk3Var.O2 = false;
        if (yk3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(ti7.a(((Long) yk3Var.K2.get(i3)).longValue(), 0L));
            }
            yk3Var.E2.q(yk3Var, arrayList2, yk3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }
}
