package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class b4a extends lm3 {
    public final rl3 g0;
    public final yk3 h0;

    public b4a(yk3 yk3Var, td9 td9Var, Activity activity, int i, int i2, rl3 rl3Var) {
        super(td9Var, activity, i, i2);
        this.h0 = yk3Var;
        this.g0 = rl3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        t3a t3aVar = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        t3aVar.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            t3aVar.d.setText(ag6.M0(2131747909, null));
            t3aVar.e.setVisibility(0);
            t3aVar.e.setText(ag6.M0(2131747910, null));
            return;
        }
        t3aVar.d.setText(ag6.M0(2131747845, null));
        t3aVar.e.setVisibility(8);
    }
}
