package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class lk2 extends LinearLayout {
    public final ok2 a;

    public lk2(ok2 ok2Var, Activity activity) {
        super(activity);
        this.a = ok2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
