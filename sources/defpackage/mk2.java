package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class mk2 extends LinearLayout {
    public final pk2 a;

    public mk2(pk2 pk2Var, Activity activity) {
        super(activity);
        this.a = pk2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
