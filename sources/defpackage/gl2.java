package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class gl2 extends LinearLayout {
    public final jl2 a;

    public gl2(jl2 jl2Var, Activity activity) {
        super(activity);
        this.a = jl2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
