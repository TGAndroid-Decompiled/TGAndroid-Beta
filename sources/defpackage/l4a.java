package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class l4a extends rm3 {
    public final xl3 g0;
    public final el3 h0;

    public l4a(el3 el3Var, ce9 ce9Var, Activity activity, int i, int i2, xl3 xl3Var) {
        super(ce9Var, activity, i, i2);
        this.h0 = el3Var;
        this.g0 = xl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        d4a d4aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        d4aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            d4aVar.d.setText(fg6.M0(2131747910, null));
            d4aVar.e.setVisibility(0);
            d4aVar.e.setText(fg6.M0(2131747911, null));
            return;
        }
        d4aVar.d.setText(fg6.M0(2131747846, null));
        d4aVar.e.setVisibility(8);
    }
}
