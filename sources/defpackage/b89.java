package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class b89 extends scc {
    public final int n3;

    public b89(e eVar, a89 a89Var, int i) {
        super(eVar, a89Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(hm.L(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(owe.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
