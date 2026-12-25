package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class kn2 extends LinearLayout {
    public final nn2 a;

    public kn2(nn2 nn2Var, Activity activity) {
        super(activity);
        this.a = nn2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
