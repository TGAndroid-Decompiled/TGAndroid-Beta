package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class e2a extends sl3 {
    public final yk3 g0;
    public final fk3 h0;

    public e2a(fk3 fk3Var, ub9 ub9Var, Activity activity, int i, int i2, yk3 yk3Var) {
        super(ub9Var, activity, i, i2);
        this.h0 = fk3Var;
        this.g0 = yk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        w1a w1aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        w1aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            w1aVar.d.setText(ue6.M0(2131747952, null));
            w1aVar.e.setVisibility(0);
            w1aVar.e.setText(ue6.M0(2131747953, null));
            return;
        }
        w1aVar.d.setText(ue6.M0(2131747888, null));
        w1aVar.e.setVisibility(8);
    }
}
