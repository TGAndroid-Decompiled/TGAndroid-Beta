package defpackage;

import android.content.Context;
import android.view.View;
public final class j66 extends jc0 {
    public final c81 e;

    public j66(c81 c81Var, Context context) {
        super(context, false);
        this.e = c81Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int h;
        int min = Math.min(3, ((l66) this.e.d).x);
        if (min == 0) {
            h = 0;
        } else {
            h = dp1.h(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(h), 1073741824), i2);
    }
}
