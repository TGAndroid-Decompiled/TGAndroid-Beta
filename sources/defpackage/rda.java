package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class rda extends tp3 {
    public final io3 o0;

    public rda(io3 io3Var, bn9 bn9Var, Activity activity, int i, int i2) {
        super(bn9Var, activity, i, i2, false, null);
        this.o0 = io3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        qda qdaVar = this.o0.r0;
        if (!this.f0 && !this.g0 && (arrayList = this.Z) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        qdaVar.e(z2, z);
        qdaVar.d.setText(on6.M0(2131747777, null));
        qdaVar.e.setVisibility(8);
    }
}
