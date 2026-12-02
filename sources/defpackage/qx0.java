package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class qx0 extends wp0 {
    public final ux0 s;

    public qx0(ux0 ux0Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.s = ux0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && ol.P1() && !ol.E && !ol.O1()) {
            Point point = ol.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
