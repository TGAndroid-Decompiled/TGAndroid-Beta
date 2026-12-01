package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class aa9 extends qec {
    public final int n3;

    public aa9(e eVar, z99 z99Var, int i) {
        super(eVar, z99Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(gl.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(xye.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
