package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class fo3 implements ck, jy4 {
    public final bp3 a;

    public fo3(bp3 bp3Var) {
        this.a = bp3Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        bp3 bp3Var = this.a;
        ArrayList arrayList = bp3Var.N2;
        bp3Var.P2 = i;
        bp3Var.Q2 = i2;
        bp3Var.R2 = false;
        if (bp3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(rr7.a(((Long) bp3Var.N2.get(i3)).longValue(), 0L));
            }
            bp3Var.H2.t(bp3Var, arrayList2, bp3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    public final void a(hp4 hp4Var) {
        bp3 bp3Var = this.a;
        if (!bp3Var.v3) {
            return;
        }
        io3 io3Var = bp3Var.G0;
        if (io3Var != null) {
            io3Var.G0.remove(hp4Var);
            io3 io3Var2 = bp3Var.G0;
            String obj = bp3Var.n0.getSearchField().getText().toString();
            View currentView = io3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !io3Var2.k0;
            if (!TextUtils.isEmpty(io3Var2.Q0)) {
                z = z2;
            }
            io3Var2.Q0 = obj;
            io3Var2.P(currentView, io3Var2.getCurrentPosition(), obj, z);
        }
        bp3Var.C5(true, null, null, false, true);
        bp3Var.c0.a.l(bp3Var.b0.r);
    }
}
