package defpackage;

import android.content.Context;
import android.view.View;
public final class nd9 extends ch9 {
    public final vd9 i3;

    public nd9(vd9 vd9Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.i3 = vd9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vd9 vd9Var = this.i3;
        za7 za7Var = vd9Var.N;
        if (za7Var != null) {
            za7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        vd9Var.f();
    }
}
