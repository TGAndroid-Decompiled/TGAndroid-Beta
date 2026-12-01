package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class d2a extends sl3 {
    public final yk3 g0;
    public final fk3 h0;

    public d2a(fk3 fk3Var, tb9 tb9Var, Activity activity, int i, int i2, yk3 yk3Var) {
        super(tb9Var, activity, i, i2);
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
        v1a v1aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        v1aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            v1aVar.d.setText(ve6.M0(2131747954, null));
            v1aVar.e.setVisibility(0);
            v1aVar.e.setText(ve6.M0(2131747955, null));
            return;
        }
        v1aVar.d.setText(ve6.M0(2131747890, null));
        v1aVar.e.setVisibility(8);
    }
}
