package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class u0a extends yk3 {
    public final mj3 l0;

    public u0a(mj3 mj3Var, ra9 ra9Var, Activity activity, int i, int i2) {
        super(ra9Var, activity, i, i2, false, null);
        this.l0 = mj3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        t0a t0aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        t0aVar.e(z2, z);
        t0aVar.d.setText(xd6.M0(2131747890, null));
        t0aVar.e.setVisibility(8);
    }
}
