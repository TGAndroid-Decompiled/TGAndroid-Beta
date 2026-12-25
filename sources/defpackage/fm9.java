package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class fm9 extends ptc {
    public final int q3;

    public fm9(e eVar, em9 em9Var, int i) {
        super(eVar, em9Var, null, null);
        this.q3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(cn.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(igf.b(this.q3, 1, 5) * 48), 1073741824));
    }
}
