package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ke9 extends pjc {
    public final int o3;

    public ke9(e eVar, je9 je9Var, int i) {
        super(eVar, je9Var, null, null);
        this.o3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(c4f.b(this.o3, 1, 5) * 48), 1073741824));
    }
}
