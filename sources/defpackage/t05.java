package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class t05 extends View {
    public final y05 a;

    public t05(y05 y05Var, Context context) {
        super(context);
        this.a = y05Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = y05.N1;
        y05 y05Var = this.a;
        ArrayList arrayList = y05Var.j1;
        cv cvVar = y05Var.q1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + y05Var.C1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
