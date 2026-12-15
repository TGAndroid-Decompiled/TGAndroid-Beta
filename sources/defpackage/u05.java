package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class u05 extends View {
    public final z05 a;

    public u05(z05 z05Var, Context context) {
        super(context);
        this.a = z05Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = z05.N1;
        z05 z05Var = this.a;
        ArrayList arrayList = z05Var.j1;
        cv cvVar = z05Var.q1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + z05Var.C1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
