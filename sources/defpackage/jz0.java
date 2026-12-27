package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class jz0 extends tr0 {
    public final nz0 s;

    public jz0(nz0 nz0Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.s = nz0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && an.S1() && !an.E && !an.R1()) {
            Point point = an.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
