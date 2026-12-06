package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ld5 extends ig5 {
    public final od5 h0;

    public ld5(od5 od5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = od5Var;
    }

    @Override
    public final void d(ig5 ig5Var) {
        td5 td5Var = this.h0.N;
        td5 td5Var2 = td5.o5;
        td5Var.v1(ig5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (ul.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
