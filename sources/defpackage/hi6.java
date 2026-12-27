package defpackage;

import android.content.Context;
import android.view.View;
public final class hi6 extends bf0 {
    public final za1 e;

    public hi6(za1 za1Var, Context context) {
        super(context, false);
        this.e = za1Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int min = Math.min(3, ((ji6) this.e.d).x);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = xr1.i(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(i3), 1073741824), i2);
    }
}
