package defpackage;

import android.content.Context;
import android.view.View;
public final class dc6 extends ie0 {
    public final u91 e;

    public dc6(u91 u91Var, Context context) {
        super(context, false);
        this.e = u91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int min = Math.min(3, ((fc6) this.e.d).x);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = mq1.i(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(i3), 1073741824), i2);
    }
}
