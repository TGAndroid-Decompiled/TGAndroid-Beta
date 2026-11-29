package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ek3 implements hk, sr4 {
    public final bl3 a;

    public ek3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    public final void a(vi4 vi4Var) {
        bl3 bl3Var = this.a;
        if (!bl3Var.s3) {
            return;
        }
        hk3 hk3Var = bl3Var.D0;
        if (hk3Var != null) {
            hk3Var.D0.remove(vi4Var);
            hk3 hk3Var2 = bl3Var.D0;
            String obj = bl3Var.k0.getSearchField().getText().toString();
            View currentView = hk3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !hk3Var2.h0;
            if (!TextUtils.isEmpty(hk3Var2.N0)) {
                z = z2;
            }
            hk3Var2.N0 = obj;
            hk3Var2.Q(currentView, hk3Var2.getCurrentPosition(), obj, z);
        }
        bl3Var.t5(true, null, null, false, true);
        bl3Var.Z.a.l(bl3Var.Y.r);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        bl3 bl3Var = this.a;
        ArrayList arrayList = bl3Var.K2;
        bl3Var.M2 = i;
        bl3Var.N2 = i2;
        bl3Var.O2 = false;
        if (bl3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(mh7.a(((Long) bl3Var.K2.get(i3)).longValue(), 0L));
            }
            bl3Var.E2.q(bl3Var, arrayList2, bl3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }
}
