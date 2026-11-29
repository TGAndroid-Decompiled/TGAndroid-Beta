package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class dk2 extends LinearLayout {
    public final gk2 a;

    public dk2(gk2 gk2Var, Activity activity) {
        super(activity);
        this.a = gk2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }
}
