package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class b65 extends View {
    public final g65 a;

    public b65(g65 g65Var, Context context) {
        super(context);
        this.a = g65Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = g65.W1;
        g65 g65Var = this.a;
        ArrayList arrayList = g65Var.m1;
        ew ewVar = g65Var.s1;
        int measuredHeight = ewVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = cn.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + g65Var.E1) - ewVar.getPaddingTop()) - M) - ewVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
