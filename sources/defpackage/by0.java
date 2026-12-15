package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class by0 extends iq0 {
    public final fy0 s;

    public by0(fy0 fy0Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.s = fy0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && bm.R1() && !bm.E && !bm.Q1()) {
            Point point = bm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
