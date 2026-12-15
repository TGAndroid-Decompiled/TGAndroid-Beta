package defpackage;

import android.content.Context;
import android.view.View;
public final class lc9 extends gg9 {
    public final tc9 g3;

    public lc9(tc9 tc9Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.g3 = tc9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tc9 tc9Var = this.g3;
        y97 y97Var = tc9Var.K;
        if (y97Var != null) {
            y97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        tc9Var.f();
    }
}
