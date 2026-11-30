package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class b1a extends al3 {
    public final gk3 g0;
    public final mj3 h0;

    public b1a(mj3 mj3Var, ra9 ra9Var, Activity activity, int i, int i2, gk3 gk3Var) {
        super(ra9Var, activity, i, i2);
        this.h0 = mj3Var;
        this.g0 = gk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        t0a t0aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        t0aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            t0aVar.d.setText(xd6.M0(2131747954, null));
            t0aVar.e.setVisibility(0);
            t0aVar.e.setText(xd6.M0(2131747955, null));
            return;
        }
        t0aVar.d.setText(xd6.M0(2131747890, null));
        t0aVar.e.setVisibility(8);
    }
}
