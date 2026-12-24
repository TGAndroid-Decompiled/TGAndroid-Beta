package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class nfa extends ar3 {
    public final gq3 j0;
    public final np3 k0;

    public nfa(np3 np3Var, uo9 uo9Var, Activity activity, int i, int i2, gq3 gq3Var) {
        super(uo9Var, activity, i, i2);
        this.k0 = np3Var;
        this.j0 = gq3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        ffa ffaVar = this.k0.m0;
        if (!this.c0 && !this.d0 && (arrayList = this.V) != null && arrayList.isEmpty() && (arrayList2 = this.W) != null && arrayList2.isEmpty() && (arrayList3 = this.Y) != null && arrayList3.isEmpty() && (arrayList4 = this.X) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        ffaVar.e(z2, z);
        if (TextUtils.isEmpty(this.h0)) {
            ffaVar.d.setText(xo6.M0(2131747797, null));
            ffaVar.e.setVisibility(0);
            ffaVar.e.setText(xo6.M0(2131747798, null));
            return;
        }
        ffaVar.d.setText(xo6.M0(2131747733, null));
        ffaVar.e.setVisibility(8);
    }
}
