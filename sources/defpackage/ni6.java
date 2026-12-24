package defpackage;

import android.content.Context;
import android.view.View;
public final class ni6 extends df0 {
    public final fb1 e;

    public ni6(fb1 fb1Var, Context context) {
        super(context, false);
        this.e = fb1Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int min = Math.min(3, ((pi6) this.e.d).x);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = ds1.i(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(i3), 1073741824), i2);
    }
}
