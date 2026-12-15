package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class pf5 extends mi5 {
    public final sf5 h0;

    public pf5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = sf5Var;
    }

    @Override
    public final void d(mi5 mi5Var) {
        xf5 xf5Var = this.h0.N;
        xf5 xf5Var2 = xf5.o5;
        xf5Var.v1(mi5Var);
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
