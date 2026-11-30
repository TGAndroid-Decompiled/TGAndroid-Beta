package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class a99 extends odc {
    public final int n3;

    public a99(e eVar, z89 z89Var, int i) {
        super(eVar, z89Var, null, null);
        this.n3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(hl.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(xxe.b(this.n3, 1, 5) * 48), 1073741824));
    }
}
