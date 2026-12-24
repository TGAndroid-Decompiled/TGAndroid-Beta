package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class e65 extends View {
    public final j65 a;

    public e65(j65 j65Var, Context context) {
        super(context);
        this.a = j65Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = j65.Q1;
        j65 j65Var = this.a;
        ArrayList arrayList = j65Var.m1;
        ew ewVar = j65Var.t1;
        int measuredHeight = ewVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = cn.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + j65Var.F1) - ewVar.getPaddingTop()) - M) - ewVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
