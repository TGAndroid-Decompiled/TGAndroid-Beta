package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class d15 extends View {
    public final i15 a;

    public d15(i15 i15Var, Context context) {
        super(context);
        this.a = i15Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = i15.N1;
        i15 i15Var = this.a;
        ArrayList arrayList = i15Var.j1;
        cv cvVar = i15Var.q1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + i15Var.C1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
