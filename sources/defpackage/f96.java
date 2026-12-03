package defpackage;

import android.content.Context;
import android.view.View;
public final class f96 extends hd0 {
    public final b91 e;

    public f96(b91 b91Var, Context context) {
        super(context, false);
        this.e = b91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int min = Math.min(3, ((h96) this.e.d).x);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = dq1.i(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(i3), 1073741824), i2);
    }
}
