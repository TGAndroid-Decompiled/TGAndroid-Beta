package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class tw0 extends zo0 {
    public final xw0 s;

    public tw0(xw0 xw0Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.s = xw0Var;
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
