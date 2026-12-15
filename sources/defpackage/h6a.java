package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class h6a extends hn3 {
    public final om3 g0;
    public final vl3 h0;

    public h6a(vl3 vl3Var, gg9 gg9Var, Activity activity, int i, int i2, om3 om3Var) {
        super(gg9Var, activity, i, i2);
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
        z5a z5aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        z5aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            z5aVar.d.setText(ki6.M0(2131747877, null));
            z5aVar.e.setVisibility(0);
            z5aVar.e.setText(ki6.M0(2131747878, null));
            return;
        }
        z5aVar.d.setText(ki6.M0(2131747813, null));
        z5aVar.e.setVisibility(8);
    }
}
