package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class e6a extends hn3 {
    public final om3 g0;
    public final vl3 h0;

    public e6a(vl3 vl3Var, dg9 dg9Var, Activity activity, int i, int i2, om3 om3Var) {
        super(dg9Var, activity, i, i2);
        this.h0 = vl3Var;
        this.g0 = om3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        w5a w5aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        w5aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            w5aVar.d.setText(hi6.M0(2131747877, null));
            w5aVar.e.setVisibility(0);
            w5aVar.e.setText(hi6.M0(2131747878, null));
            return;
        }
        w5aVar.d.setText(hi6.M0(2131747813, null));
        w5aVar.e.setVisibility(8);
    }
}
