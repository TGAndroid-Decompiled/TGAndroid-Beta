package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class gfa extends yq3 {
    public final np3 o0;

    public gfa(np3 np3Var, uo9 uo9Var, Activity activity, int i, int i2) {
        super(uo9Var, activity, i, i2, false, null);
        this.o0 = np3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        ffa ffaVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        ffaVar.e(z2, z);
        ffaVar.d.setText(xo6.M0(2131747733, null));
        ffaVar.e.setVisibility(8);
    }
}
