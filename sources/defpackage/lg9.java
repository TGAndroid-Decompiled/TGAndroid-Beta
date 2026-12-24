package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class lg9 extends pmc {
    public final int n3;

    public lg9(e eVar, kg9 kg9Var, int i) {
        super(eVar, kg9Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(t7f.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
