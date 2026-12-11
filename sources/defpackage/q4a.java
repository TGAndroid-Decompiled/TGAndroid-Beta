package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class q4a extends sm3 {
    public final hl3 l0;

    public q4a(hl3 hl3Var, ye9 ye9Var, Activity activity, int i, int i2) {
        super(ye9Var, activity, i, i2, false, null);
        this.l0 = hl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        p4a p4aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        p4aVar.e(z2, z);
        p4aVar.d.setText(jh6.M0(2131747829, null));
        p4aVar.e.setVisibility(8);
    }
}
