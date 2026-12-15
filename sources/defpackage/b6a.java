package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class b6a extends hn3 {
    public final nm3 g0;
    public final ul3 h0;

    public b6a(ul3 ul3Var, ag9 ag9Var, Activity activity, int i, int i2, nm3 nm3Var) {
        super(ag9Var, activity, i, i2);
        this.h0 = ul3Var;
        this.g0 = nm3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        t5a t5aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        t5aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            t5aVar.d.setText(fi6.M0(2131747877, null));
            t5aVar.e.setVisibility(0);
            t5aVar.e.setText(fi6.M0(2131747878, null));
            return;
        }
        t5aVar.d.setText(fi6.M0(2131747813, null));
        t5aVar.e.setVisibility(8);
    }
}
