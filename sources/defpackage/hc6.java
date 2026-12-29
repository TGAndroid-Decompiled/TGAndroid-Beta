package defpackage;

import android.content.Context;
import android.view.View;
public final class hc6 extends ie0 {
    public final v91 e;

    public hc6(v91 v91Var, Context context) {
        super(context, false);
        this.e = v91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int min = Math.min(3, ((jc6) this.e.d).x);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = oq1.i(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(i3), 1073741824), i2);
    }
}
