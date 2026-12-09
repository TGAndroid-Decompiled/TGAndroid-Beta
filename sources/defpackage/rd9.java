package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class rd9 extends gic {
    public final int o3;

    public rd9(e eVar, qd9 qd9Var, int i) {
        super(eVar, qd9Var, null, null);
        this.o3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(r2f.b(this.o3, 1, 5) * 48), 1073741824));
    }
}
