package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class nz9 extends wk3 {
    public final kj3 l0;

    public nz9(kj3 kj3Var, l99 l99Var, Activity activity, int i, int i2) {
        super(l99Var, activity, i, i2, false, null);
        this.l0 = kj3Var;
    }

    @Override
    public final void O(boolean z) {
        boolean z2;
        ArrayList arrayList;
        super.O(z);
        mz9 mz9Var = this.l0.o0;
        if (!this.c0 && !this.d0 && (arrayList = this.W) != null && arrayList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        mz9Var.e(z2, z);
        mz9Var.d.setText(sc6.M0(2131747890, null));
        mz9Var.e.setVisibility(8);
    }
}
