package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class fd5 extends cg5 {
    public final id5 h0;

    public fd5(id5 id5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = id5Var;
    }

    @Override
    public final void d(cg5 cg5Var) {
        nd5 nd5Var = this.h0.N;
        nd5 nd5Var2 = nd5.o5;
        nd5Var.v1(cg5Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (pl.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(420.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
