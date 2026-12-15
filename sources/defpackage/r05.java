package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class r05 extends View {
    public final w05 a;

    public r05(w05 w05Var, Context context) {
        super(context);
        this.a = w05Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = w05.N1;
        w05 w05Var = this.a;
        ArrayList arrayList = w05Var.j1;
        cv cvVar = w05Var.q1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + w05Var.C1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
