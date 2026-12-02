package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class u2a extends lm3 {
    public final rl3 g0;
    public final yk3 h0;

    public u2a(yk3 yk3Var, mc9 mc9Var, Activity activity, int i, int i2, rl3 rl3Var) {
        super(mc9Var, activity, i, i2);
        this.h0 = yk3Var;
        this.g0 = rl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        m2a m2aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        m2aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            m2aVar.d.setText(pf6.M0(2131747949, null));
            m2aVar.e.setVisibility(0);
            m2aVar.e.setText(pf6.M0(2131747950, null));
            return;
        }
        m2aVar.d.setText(pf6.M0(2131747885, null));
        m2aVar.e.setVisibility(8);
    }
}
