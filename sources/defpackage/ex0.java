package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class ex0 extends kp0 {
    public final ix0 s;

    public ex0(ix0 ix0Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.s = ix0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && gl.P1() && !gl.E && !gl.O1()) {
            Point point = gl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
