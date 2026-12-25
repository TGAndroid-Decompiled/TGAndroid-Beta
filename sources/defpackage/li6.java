package defpackage;

import android.content.Context;
import android.view.View;
public final class li6 extends df0 {
    public final db1 e;

    public li6(db1 db1Var, Context context) {
        super(context, false);
        this.e = db1Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int min = Math.min(3, ((ni6) this.e.d).x);
        if (min == 0) {
            i3 = 0;
        } else {
            i3 = bs1.i(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(i3), 1073741824), i2);
    }
}
