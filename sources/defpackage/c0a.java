package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class c0a extends vl3 {
    public final bl3 g0;
    public final hk3 h0;

    public c0a(hk3 hk3Var, u99 u99Var, Activity activity, int i, int i2, bl3 bl3Var) {
        super(u99Var, activity, i, i2);
        this.h0 = hk3Var;
        this.g0 = bl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        uz9 uz9Var = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        uz9Var.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            uz9Var.d.setText(nd6.M0(2131747930, null));
            uz9Var.e.setVisibility(0);
            uz9Var.e.setText(nd6.M0(2131747931, null));
            return;
        }
        uz9Var.d.setText(nd6.M0(2131747866, null));
        uz9Var.e.setVisibility(8);
    }
}
