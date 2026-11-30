package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class gj3 implements gj, nr4 {
    public final dk3 a;

    public gj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    public final void a(mi4 mi4Var) {
        dk3 dk3Var = this.a;
        if (!dk3Var.s3) {
            return;
        }
        kj3 kj3Var = dk3Var.D0;
        if (kj3Var != null) {
            kj3Var.D0.remove(mi4Var);
            kj3 kj3Var2 = dk3Var.D0;
            String obj = dk3Var.k0.getSearchField().getText().toString();
            View currentView = kj3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !kj3Var2.h0;
            if (!TextUtils.isEmpty(kj3Var2.N0)) {
                z = z2;
            }
            kj3Var2.N0 = obj;
            kj3Var2.Q(currentView, kj3Var2.getCurrentPosition(), obj, z);
        }
        dk3Var.s5(true, null, null, false, true);
        dk3Var.Z.a.l(dk3Var.Y.r);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        dk3 dk3Var = this.a;
        ArrayList arrayList = dk3Var.K2;
        dk3Var.M2 = i;
        dk3Var.N2 = i2;
        dk3Var.O2 = false;
        if (dk3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(qg7.a(((Long) dk3Var.K2.get(i3)).longValue(), 0L));
            }
            dk3Var.E2.q(dk3Var, arrayList2, dk3Var.D1.getFieldText(), false, z, i, i2, null);
        }
    }
}
