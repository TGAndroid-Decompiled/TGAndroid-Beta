package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class va9 extends pfc {
    public final int n3;

    public va9(e eVar, ua9 ua9Var, int i) {
        super(eVar, ua9Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(ol.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(yze.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
