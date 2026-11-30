package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class fj2 extends LinearLayout {
    public final ij2 a;

    public fj2(ij2 ij2Var, Activity activity) {
        super(activity);
        this.a = ij2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }
}
