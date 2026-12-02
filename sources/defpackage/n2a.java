package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class n2a extends jm3 {
    public final yk3 l0;

    public n2a(yk3 yk3Var, mc9 mc9Var, Activity activity, int i, int i2) {
        super(mc9Var, activity, i, i2, false, null);
        this.l0 = yk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        m2a m2aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        m2aVar.e(z2, z);
        m2aVar.d.setText(pf6.M0(2131747885, null));
        m2aVar.e.setVisibility(8);
    }
}
