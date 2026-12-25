package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class gea extends wq3 {
    public final lp3 o0;

    public gea(lp3 lp3Var, un9 un9Var, Activity activity, int i, int i2) {
        super(un9Var, activity, i, i2, false, null);
        this.o0 = lp3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        fea feaVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        feaVar.e(z2, z);
        feaVar.d.setText(uo6.M0(2131747736, null));
        feaVar.e.setVisibility(8);
    }
}
