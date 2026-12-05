package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class rx0 extends xp0 {
    public final vx0 s;

    public rx0(vx0 vx0Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.s = vx0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && pl.Q1() && !pl.E && !pl.P1()) {
            Point point = pl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
