package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class mf5 extends ji5 {
    public final pf5 h0;

    public mf5(pf5 pf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = pf5Var;
    }

    @Override
    public final void d(ji5 ji5Var) {
        uf5 uf5Var = this.h0.N;
        uf5 uf5Var2 = uf5.o5;
        uf5Var.v1(ji5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
