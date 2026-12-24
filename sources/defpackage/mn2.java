package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class mn2 extends LinearLayout {
    public final pn2 a;

    public mn2(pn2 pn2Var, Activity activity) {
        super(activity);
        this.a = pn2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
