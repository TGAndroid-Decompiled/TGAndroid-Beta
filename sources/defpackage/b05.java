package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class b05 extends View {
    public final g05 a;

    public b05(g05 g05Var, Context context) {
        super(context);
        this.a = g05Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = g05.M1;
        g05 g05Var = this.a;
        ArrayList arrayList = g05Var.j1;
        cv cvVar = g05Var.p1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + g05Var.B1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
