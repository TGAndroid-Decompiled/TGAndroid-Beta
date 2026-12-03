package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class vk3 implements oj, ht4 {
    public final rl3 a;

    public vk3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    public final void a(jk4 jk4Var) {
        rl3 rl3Var = this.a;
        if (!rl3Var.s3) {
            return;
        }
        yk3 yk3Var = rl3Var.D0;
        if (yk3Var != null) {
            yk3Var.D0.remove(jk4Var);
            yk3 yk3Var2 = rl3Var.D0;
            String obj = rl3Var.k0.getSearchField().getText().toString();
            View currentView = yk3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !yk3Var2.h0;
            if (!TextUtils.isEmpty(yk3Var2.N0)) {
                z = z2;
            }
            yk3Var2.N0 = obj;
            yk3Var2.O(currentView, yk3Var2.getCurrentPosition(), obj, z);
        }
        rl3Var.t5(true, null, null, false, true);
        rl3Var.Z.a.l(rl3Var.Y.r);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        rl3 rl3Var = this.a;
        ArrayList arrayList = rl3Var.K2;
        rl3Var.M2 = i;
        rl3Var.N2 = i2;
        rl3Var.O2 = false;
        if (rl3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(nj7.a(((Long) rl3Var.K2.get(i3)).longValue(), 0L));
            }
            rl3Var.E2.r(rl3Var, arrayList2, rl3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }
}
