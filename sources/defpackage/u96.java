package defpackage;

import android.content.Context;
import android.view.View;
public final class u96 extends md0 {
    public final g91 e;

    public u96(g91 g91Var, Context context) {
        super(context, false);
        this.e = g91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int j;
        int min = Math.min(3, ((w96) this.e.d).x);
        if (min == 0) {
            j = 0;
        } else {
            j = iq1.j(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(j), 1073741824), i2);
    }
}
