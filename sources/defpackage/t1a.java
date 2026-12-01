package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class t1a extends ql3 {
    public final fk3 l0;

    public t1a(fk3 fk3Var, qb9 qb9Var, Activity activity, int i, int i2) {
        super(qb9Var, activity, i, i2, false, null);
        this.l0 = fk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        s1a s1aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        s1aVar.e(z2, z);
        s1aVar.d.setText(ue6.M0(2131747890, null));
        s1aVar.e.setVisibility(8);
    }
}
