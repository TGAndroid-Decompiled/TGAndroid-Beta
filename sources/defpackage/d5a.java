package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class d5a extends rn3 {
    public final hm3 o0;

    public d5a(hm3 hm3Var, kf9 kf9Var, Activity activity, int i, int i2) {
        super(kf9Var, activity, i, i2, false, null);
        this.o0 = hm3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        c5a c5aVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        c5aVar.e(z2, z);
        c5aVar.d.setText(ki6.M0(2131747736, null));
        c5aVar.e.setVisibility(8);
    }
}
