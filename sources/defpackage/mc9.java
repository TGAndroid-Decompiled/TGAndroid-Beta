package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class mc9 extends mhc {
    public final int o3;

    public mc9(e eVar, lc9 lc9Var, int i) {
        super(eVar, lc9Var, null, null);
        this.o3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(ul.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(t1f.b(this.o3, 1, 5) * 48), 1073741824));
    }
}
