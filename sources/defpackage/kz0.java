package defpackage;

import android.graphics.Point;
import android.view.View;
import org.telegram.ui.ActionBar.a;
public final class kz0 extends a {
    @Override
    public final void onMeasure(int i, int i2) {
        if (an.S1() && !an.E && !an.R1()) {
            Point point = an.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
