package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class dc9 extends fhc {
    public final int n3;

    public dc9(e eVar, cc9 cc9Var, int i) {
        super(eVar, cc9Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(pl.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(p1f.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
