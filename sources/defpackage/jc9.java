package defpackage;

import android.content.Context;
import android.view.View;
public final class jc9 extends eg9 {
    public final rc9 g3;

    public jc9(rc9 rc9Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.g3 = rc9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rc9 rc9Var = this.g3;
        w97 w97Var = rc9Var.K;
        if (w97Var != null) {
            w97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        rc9Var.f();
    }
}
