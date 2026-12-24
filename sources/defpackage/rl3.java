package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class rl3 implements bk, nu4 {
    public final om3 a;

    public rl3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        om3 om3Var = this.a;
        ArrayList arrayList = om3Var.K2;
        om3Var.M2 = i;
        om3Var.N2 = i2;
        om3Var.O2 = false;
        if (om3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(dn7.a(((Long) om3Var.K2.get(i3)).longValue(), 0L));
            }
            om3Var.E2.r(om3Var, arrayList2, om3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }

    public final void a(ml4 ml4Var) {
        om3 om3Var = this.a;
        if (!om3Var.s3) {
            return;
        }
        ul3 ul3Var = om3Var.D0;
        if (ul3Var != null) {
            ul3Var.D0.remove(ml4Var);
            ul3 ul3Var2 = om3Var.D0;
            String obj = om3Var.k0.getSearchField().getText().toString();
            View currentView = ul3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !ul3Var2.h0;
            if (!TextUtils.isEmpty(ul3Var2.N0)) {
                z = z2;
            }
            ul3Var2.N0 = obj;
            ul3Var2.P(currentView, ul3Var2.getCurrentPosition(), obj, z);
        }
        om3Var.u5(true, null, null, false, true);
        om3Var.Z.a.l(om3Var.Y.r);
    }
}
