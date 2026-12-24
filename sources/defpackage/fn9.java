package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class fn9 extends yuc {
    public final int q3;

    public fn9(e eVar, en9 en9Var, int i) {
        super(eVar, en9Var, null, null);
        this.q3 = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(cn.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(qhf.b(this.q3, 1, 5) * 48), 1073741824));
    }
}
