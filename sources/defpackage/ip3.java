package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ip3 implements cl, lz4 {
    public final eq3 a;

    public ip3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        eq3 eq3Var = this.a;
        ArrayList arrayList = eq3Var.N2;
        eq3Var.P2 = i;
        eq3Var.Q2 = i2;
        eq3Var.R2 = false;
        if (eq3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(ps7.a(((Long) eq3Var.N2.get(i3)).longValue(), 0L));
            }
            eq3Var.H2.t(eq3Var, arrayList2, eq3Var.G1.getFieldText(), false, z, i, i2, null);
        }
    }

    public final void a(lq4 lq4Var) {
        eq3 eq3Var = this.a;
        if (!eq3Var.v3) {
            return;
        }
        lp3 lp3Var = eq3Var.G0;
        if (lp3Var != null) {
            lp3Var.G0.remove(lq4Var);
            lp3 lp3Var2 = eq3Var.G0;
            String obj = eq3Var.n0.getSearchField().getText().toString();
            View currentView = lp3Var2.getCurrentView();
            boolean z = true;
            boolean z2 = !lp3Var2.k0;
            if (!TextUtils.isEmpty(lp3Var2.Q0)) {
                z = z2;
            }
            lp3Var2.Q0 = obj;
            lp3Var2.P(currentView, lp3Var2.getCurrentPosition(), obj, z);
        }
        eq3Var.B5(true, null, null, false, true);
        eq3Var.c0.a.l(eq3Var.b0.r);
    }
}
