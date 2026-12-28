package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class k5a extends tn3 {
    public final zm3 j0;
    public final hm3 k0;

    public k5a(hm3 hm3Var, kf9 kf9Var, Activity activity, int i, int i2, zm3 zm3Var) {
        super(kf9Var, activity, i, i2);
        this.k0 = hm3Var;
        this.j0 = zm3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        c5a c5aVar = this.k0.m0;
        if (!this.c0 && !this.d0 && (arrayList = this.V) != null && arrayList.isEmpty() && (arrayList2 = this.W) != null && arrayList2.isEmpty() && (arrayList3 = this.Y) != null && arrayList3.isEmpty() && (arrayList4 = this.X) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        c5aVar.e(z2, z);
        if (TextUtils.isEmpty(this.h0)) {
            c5aVar.d.setText(ki6.M0(2131747800, null));
            c5aVar.e.setVisibility(0);
            c5aVar.e.setText(ki6.M0(2131747801, null));
            return;
        }
        c5aVar.d.setText(ki6.M0(2131747736, null));
        c5aVar.e.setVisibility(8);
    }
}
