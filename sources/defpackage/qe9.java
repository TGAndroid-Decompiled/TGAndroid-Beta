package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class qe9 extends akc {
    public final int o3;

    public qe9(e eVar, pe9 pe9Var, int i) {
        super(eVar, pe9Var, null, null);
        this.o3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(bm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(q4f.b(this.o3, 1, 5) * 48), 1073741824));
    }
}
