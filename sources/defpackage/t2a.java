package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class t2a extends lm3 {
    public final rl3 g0;
    public final yk3 h0;

    public t2a(yk3 yk3Var, lc9 lc9Var, Activity activity, int i, int i2, rl3 rl3Var) {
        super(lc9Var, activity, i, i2);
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
        l2a l2aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        l2aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            l2aVar.d.setText(of6.M0(2131747949, null));
            l2aVar.e.setVisibility(0);
            l2aVar.e.setText(of6.M0(2131747950, null));
            return;
        }
        l2aVar.d.setText(of6.M0(2131747885, null));
        l2aVar.e.setVisibility(8);
    }
}
