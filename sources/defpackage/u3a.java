package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class u3a extends jm3 {
    public final yk3 l0;

    public u3a(yk3 yk3Var, td9 td9Var, Activity activity, int i, int i2) {
        super(td9Var, activity, i, i2, false, null);
        this.l0 = yk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        t3a t3aVar = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        t3aVar.e(z2, z);
        t3aVar.d.setText(ag6.M0(2131747845, null));
        t3aVar.e.setVisibility(8);
    }
}
