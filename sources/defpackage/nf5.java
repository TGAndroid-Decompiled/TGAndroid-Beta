package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class nf5 extends ki5 {
    public final qf5 h0;

    public nf5(qf5 qf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = qf5Var;
    }

    @Override
    public final void d(ki5 ki5Var) {
        vf5 vf5Var = this.h0.N;
        vf5 vf5Var2 = vf5.o5;
        vf5Var.v1(ki5Var);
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
