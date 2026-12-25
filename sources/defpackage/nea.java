package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class nea extends yq3 {
    public final eq3 j0;
    public final lp3 k0;

    public nea(lp3 lp3Var, un9 un9Var, Activity activity, int i, int i2, eq3 eq3Var) {
        super(un9Var, activity, i, i2);
        this.k0 = lp3Var;
        this.j0 = eq3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        fea feaVar = this.k0.m0;
        if (!this.c0 && !this.d0 && (arrayList = this.V) != null && arrayList.isEmpty() && (arrayList2 = this.W) != null && arrayList2.isEmpty() && (arrayList3 = this.Y) != null && arrayList3.isEmpty() && (arrayList4 = this.X) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        feaVar.e(z2, z);
        if (TextUtils.isEmpty(this.h0)) {
            feaVar.d.setText(uo6.M0(2131747800, null));
            feaVar.e.setVisibility(0);
            feaVar.e.setText(uo6.M0(2131747801, null));
            return;
        }
        feaVar.d.setText(uo6.M0(2131747736, null));
        feaVar.e.setVisibility(8);
    }
}
