package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ea9 extends vec {
    public final int n3;

    public ea9(e eVar, da9 da9Var, int i) {
        super(eVar, da9Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(gl.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(bze.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
