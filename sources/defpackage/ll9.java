package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ll9 extends qsc {
    public final int r3;

    public ll9(e eVar, kl9 kl9Var, int i) {
        super(eVar, kl9Var, null, null);
        this.r3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(cm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(dff.b(this.r3, 1, 5) * 48), 1073741824));
    }
}
