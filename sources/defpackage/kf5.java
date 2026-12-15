package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class kf5 extends hi5 {
    public final nf5 h0;

    public kf5(nf5 nf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = nf5Var;
    }

    @Override
    public final void d(hi5 hi5Var) {
        sf5 sf5Var = this.h0.N;
        sf5 sf5Var2 = sf5.o5;
        sf5Var.v1(hi5Var);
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
