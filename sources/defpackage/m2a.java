package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class m2a extends jm3 {
    public final yk3 l0;

    public m2a(yk3 yk3Var, lc9 lc9Var, Activity activity, int i, int i2) {
        super(lc9Var, activity, i, i2, false, null);
        this.l0 = yk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        l2a l2aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        l2aVar.e(z2, z);
        l2aVar.d.setText(of6.M0(2131747885, null));
        l2aVar.e.setVisibility(8);
    }
}
