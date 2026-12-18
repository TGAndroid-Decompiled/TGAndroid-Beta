package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class py0 extends yq0 {
    public final ty0 s;

    public py0(ty0 ty0Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.s = ty0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && cm.R1() && !cm.E && !cm.Q1()) {
            Point point = cm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
