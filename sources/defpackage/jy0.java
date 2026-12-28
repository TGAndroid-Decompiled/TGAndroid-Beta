package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class jy0 extends vq0 {
    public final ny0 s;

    public jy0(ny0 ny0Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.s = ny0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && nm.S1() && !nm.E && !nm.R1()) {
            Point point = nm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
