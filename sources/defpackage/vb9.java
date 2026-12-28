package defpackage;

import android.content.Context;
import android.view.View;
public final class vb9 extends kf9 {
    public final dc9 i3;

    public vb9(dc9 dc9Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.i3 = dc9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dc9 dc9Var = this.i3;
        t97 t97Var = dc9Var.N;
        if (t97Var != null) {
            t97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        dc9Var.f();
    }
}
