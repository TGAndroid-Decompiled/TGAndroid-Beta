package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class g7a extends un3 {
    public final an3 j0;
    public final im3 k0;

    public g7a(im3 im3Var, ch9 ch9Var, Activity activity, int i, int i2, an3 an3Var) {
        super(ch9Var, activity, i, i2);
        this.k0 = im3Var;
        this.j0 = an3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        y6a y6aVar = this.k0.m0;
        if (!this.c0 && !this.d0 && (arrayList = this.V) != null && arrayList.isEmpty() && (arrayList2 = this.W) != null && arrayList2.isEmpty() && (arrayList3 = this.Y) != null && arrayList3.isEmpty() && (arrayList4 = this.X) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        y6aVar.e(z2, z);
        if (TextUtils.isEmpty(this.h0)) {
            y6aVar.d.setText(fj6.M0(2131747767, null));
            y6aVar.e.setVisibility(0);
            y6aVar.e.setText(fj6.M0(2131747768, null));
            return;
        }
        y6aVar.d.setText(fj6.M0(2131747703, null));
        y6aVar.e.setVisibility(8);
    }
}
