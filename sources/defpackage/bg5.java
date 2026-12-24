package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class bg5 extends xi5 {
    public final eg5 h0;

    public bg5(eg5 eg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = eg5Var;
    }

    @Override
    public final void d(xi5 xi5Var) {
        jg5 jg5Var = this.h0.N;
        jg5 jg5Var2 = jg5.o5;
        jg5Var.w1(xi5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (bm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
