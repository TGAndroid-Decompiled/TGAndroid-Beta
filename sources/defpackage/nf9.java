package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class nf9 extends l8f {
    public final int q3;

    public nf9(e eVar, mf9 mf9Var, int i) {
        super(eVar, mf9Var, null, null);
        this.q3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(nm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(mvh.b(this.q3, 1, 5) * 48), 1073741824));
    }
}
