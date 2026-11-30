package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class ej2 extends LinearLayout {
    public final hj2 a;

    public ej2(hj2 hj2Var, Activity activity) {
        super(activity);
        this.a = hj2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }
}
