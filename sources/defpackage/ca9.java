package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ca9 extends pgf {
    public final int q3;

    public ca9(e eVar, ba9 ba9Var, int i) {
        super(eVar, ba9Var, null, null);
        this.q3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(pm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(o3i.b(this.q3, 1, 5) * 48), 1073741824));
    }
}
