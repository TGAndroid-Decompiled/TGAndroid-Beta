package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class jj3 implements hj, sr4 {
    public final gk3 a;

    public jj3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    public final void a(ti4 ti4Var) {
        gk3 gk3Var = this.a;
        if (!gk3Var.s3) {
            return;
        }
        mj3 mj3Var = gk3Var.D0;
        if (mj3Var != null) {
            mj3Var.D0.remove(ti4Var);
            mj3 mj3Var2 = gk3Var.D0;
            String obj = gk3Var.k0.getSearchField().getText().toString();
            View currentView = mj3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !mj3Var2.h0;
            if (!TextUtils.isEmpty(mj3Var2.N0)) {
                z = z2;
            }
            mj3Var2.N0 = obj;
            mj3Var2.Q(currentView, mj3Var2.getCurrentPosition(), obj, z);
        }
        gk3Var.s5(true, null, null, false, true);
        gk3Var.Z.a.l(gk3Var.Y.r);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        gk3 gk3Var = this.a;
        ArrayList arrayList = gk3Var.K2;
        gk3Var.M2 = i;
        gk3Var.N2 = i2;
        gk3Var.O2 = false;
        if (gk3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(th7.a(((Long) gk3Var.K2.get(i3)).longValue(), 0L));
            }
            gk3Var.E2.q(gk3Var, arrayList2, gk3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }
}
