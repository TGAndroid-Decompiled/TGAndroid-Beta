package defpackage;

import android.content.Context;
import android.view.View;
public final class bk9 extends un9 {
    public final jk9 i3;

    public bk9(jk9 jk9Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.i3 = jk9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jk9 jk9Var = this.i3;
        mg7 mg7Var = jk9Var.N;
        if (mg7Var != null) {
            mg7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        jk9Var.f();
    }
}
