package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class a6a extends fn3 {
    public final vl3 l0;

    public a6a(vl3 vl3Var, gg9 gg9Var, Activity activity, int i, int i2) {
        super(gg9Var, activity, i, i2, false, null);
        this.l0 = vl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        z5a z5aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        z5aVar.e(z2, z);
        z5aVar.d.setText(ki6.M0(2131747813, null));
        z5aVar.e.setVisibility(8);
    }
}
