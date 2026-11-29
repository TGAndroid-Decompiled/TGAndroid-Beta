package defpackage;

import android.content.Context;
import android.view.View;
public final class e76 extends jd0 {
    public final d91 e;

    public e76(d91 d91Var, Context context) {
        super(context, false);
        this.e = d91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int h;
        int min = Math.min(3, ((g76) this.e.d).x);
        if (min == 0) {
            h = 0;
        } else {
            h = bq1.h(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(h), 1073741824), i2);
    }
}
