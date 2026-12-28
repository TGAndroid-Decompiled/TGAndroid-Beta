package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vd9 extends t4f {
    public final int q3;

    public vd9(e eVar, ud9 ud9Var, int i) {
        super(eVar, ud9Var, null, null);
        this.q3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(nm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(trh.b(this.q3, 1, 5) * 48), 1073741824));
    }
}
