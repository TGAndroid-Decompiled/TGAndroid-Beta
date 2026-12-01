package defpackage;

import android.content.Context;
import android.view.View;
public final class j86 extends tc0 {
    public final o81 e;

    public j86(o81 o81Var, Context context) {
        super(context, false);
        this.e = o81Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int h;
        int min = Math.min(3, ((l86) this.e.d).x);
        if (min == 0) {
            h = 0;
        } else {
            h = pp1.h(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(h), 1073741824), i2);
    }
}
