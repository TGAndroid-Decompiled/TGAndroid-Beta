package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class id9 extends whc {
    public final int o3;

    public id9(e eVar, hd9 hd9Var, int i) {
        super(eVar, hd9Var, null, null);
        this.o3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(am.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(i2f.b(this.o3, 1, 5) * 48), 1073741824));
    }
}
