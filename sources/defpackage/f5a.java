package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class f5a extends vm3 {
    public final bm3 g0;
    public final il3 h0;

    public f5a(il3 il3Var, hf9 hf9Var, Activity activity, int i, int i2, bm3 bm3Var) {
        super(hf9Var, activity, i, i2);
        this.h0 = il3Var;
        this.g0 = bm3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        x4a x4aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        x4aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            x4aVar.d.setText(kh6.M0(2131747901, null));
            x4aVar.e.setVisibility(0);
            x4aVar.e.setText(kh6.M0(2131747902, null));
            return;
        }
        x4aVar.d.setText(kh6.M0(2131747837, null));
        x4aVar.e.setVisibility(8);
    }
}
