package defpackage;

import android.content.Context;
import android.view.View;
public final class mc6 extends sd0 {
    public final m91 e;

    public mc6(m91 m91Var, Context context) {
        super(context, false);
        this.e = m91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int l;
        int min = Math.min(3, ((oc6) this.e.d).x);
        if (min == 0) {
            l = 0;
        } else {
            l = xr1.l(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(l), 1073741824), i2);
    }
}
