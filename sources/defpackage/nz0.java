package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class nz0 extends xr0 {
    public final rz0 s;

    public nz0(rz0 rz0Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.s = rz0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && cn.S1() && !cn.E && !cn.R1()) {
            Point point = cn.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
