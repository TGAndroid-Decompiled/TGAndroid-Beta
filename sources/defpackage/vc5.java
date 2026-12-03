package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class vc5 extends tf5 {
    public final yc5 h0;

    public vc5(yc5 yc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = yc5Var;
    }

    @Override
    public final void d(tf5 tf5Var) {
        dd5 dd5Var = this.h0.N;
        dd5 dd5Var2 = dd5.o5;
        dd5Var.v1(tf5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (ol.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
