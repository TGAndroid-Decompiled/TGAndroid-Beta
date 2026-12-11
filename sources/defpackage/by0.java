package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class by0 extends iq0 {
    public final fy0 s;

    public by0(fy0 fy0Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.s = fy0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && am.R1() && !am.E && !am.Q1()) {
            Point point = am.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
