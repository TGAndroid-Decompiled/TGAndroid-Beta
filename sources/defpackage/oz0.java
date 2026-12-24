package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class oz0 extends yr0 {
    public final sz0 s;

    public oz0(sz0 sz0Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.s = sz0Var;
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
