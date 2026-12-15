package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class u5a extends fn3 {
    public final ul3 l0;

    public u5a(ul3 ul3Var, ag9 ag9Var, Activity activity, int i, int i2) {
        super(ag9Var, activity, i, i2, false, null);
        this.l0 = ul3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        t5a t5aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        t5aVar.e(z2, z);
        t5aVar.d.setText(fi6.M0(2131747813, null));
        t5aVar.e.setVisibility(8);
    }
}
