package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class e4a extends pm3 {
    public final el3 l0;

    public e4a(el3 el3Var, ce9 ce9Var, Activity activity, int i, int i2) {
        super(ce9Var, activity, i, i2, false, null);
        this.l0 = el3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        d4a d4aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        d4aVar.e(z2, z);
        d4aVar.d.setText(fg6.M0(2131747846, null));
        d4aVar.e.setVisibility(8);
    }
}
