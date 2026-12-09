package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class pe5 extends mh5 {
    public final se5 h0;

    public pe5(se5 se5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = se5Var;
    }

    @Override
    public final void d(mh5 mh5Var) {
        xe5 xe5Var = this.h0.N;
        xe5 xe5Var2 = xe5.o5;
        xe5Var.v1(mh5Var);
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
