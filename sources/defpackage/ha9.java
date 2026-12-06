package defpackage;

import android.content.Context;
import android.view.View;
public final class ha9 extends ce9 {
    public final pa9 g3;

    public ha9(pa9 pa9Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.g3 = pa9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pa9 pa9Var = this.g3;
        f87 f87Var = pa9Var.K;
        if (f87Var != null) {
            f87Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        pa9Var.f();
    }
}
