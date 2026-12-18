package defpackage;

import android.content.Context;
import android.view.View;
public final class hj9 extends bn9 {
    public final pj9 j3;

    public hj9(pj9 pj9Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.j3 = pj9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pj9 pj9Var = this.j3;
        of7 of7Var = pj9Var.N;
        if (of7Var != null) {
            of7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        pj9Var.f();
    }
}
