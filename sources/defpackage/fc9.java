package defpackage;

import android.content.Context;
import android.view.View;
public final class fc9 extends ag9 {
    public final nc9 g3;

    public fc9(nc9 nc9Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.g3 = nc9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nc9 nc9Var = this.g3;
        s97 s97Var = nc9Var.K;
        if (s97Var != null) {
            s97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        nc9Var.f();
    }
}
