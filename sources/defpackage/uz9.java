package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
public final class uz9 extends yk3 {
    public final dk3 g0;
    public final kj3 h0;

    public uz9(kj3 kj3Var, l99 l99Var, Activity activity, int i, int i2, dk3 dk3Var) {
        super(l99Var, activity, i, i2);
        this.h0 = kj3Var;
        this.g0 = dk3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        mz9 mz9Var = this.h0.j0;
        if (!this.Z && !this.a0 && (arrayList = this.S) != null && arrayList.isEmpty() && (arrayList2 = this.T) != null && arrayList2.isEmpty() && (arrayList3 = this.V) != null && arrayList3.isEmpty() && (arrayList4 = this.U) != null && arrayList4.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        mz9Var.e(z2, z);
        if (TextUtils.isEmpty(this.e0)) {
            mz9Var.d.setText(sc6.M0(2131747954, null));
            mz9Var.e.setVisibility(0);
            mz9Var.e.setText(sc6.M0(2131747955, null));
            return;
        }
        mz9Var.d.setText(sc6.M0(2131747890, null));
        mz9Var.e.setVisibility(8);
    }
}
