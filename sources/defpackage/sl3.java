package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class sl3 implements bk, ou4 {
    public final om3 a;

    public sl3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        om3 om3Var = this.a;
        ArrayList arrayList = om3Var.K2;
        om3Var.M2 = i;
        om3Var.N2 = i2;
        om3Var.O2 = false;
        if (om3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(bm7.a(((Long) om3Var.K2.get(i3)).longValue(), 0L));
            }
            om3Var.E2.r(om3Var, arrayList2, om3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }

    public final void a(ql4 ql4Var) {
        om3 om3Var = this.a;
        if (!om3Var.s3) {
            return;
        }
        vl3 vl3Var = om3Var.D0;
        if (vl3Var != null) {
            vl3Var.D0.remove(ql4Var);
            vl3 vl3Var2 = om3Var.D0;
            String obj = om3Var.k0.getSearchField().getText().toString();
            View currentView = vl3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !vl3Var2.h0;
            if (!TextUtils.isEmpty(vl3Var2.N0)) {
                z = z2;
            }
            vl3Var2.N0 = obj;
            vl3Var2.P(currentView, vl3Var2.getCurrentPosition(), obj, z);
        }
        om3Var.u5(true, null, null, false, true);
        om3Var.Z.a.l(om3Var.Y.r);
    }
}
