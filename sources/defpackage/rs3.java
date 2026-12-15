package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class rs3 extends vh0 {
    public ws3 d;

    @Override
    public final jg9 a() {
        ws3 ws3Var = new ws3(glc.t0, this.a);
        this.d = ws3Var;
        ws3Var.r = this;
        return ws3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ws3 ws3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = ws3Var.f;
        ys3 ys3Var = new ys3(context, ws3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ys3Var.a((xs3) arrayList.get(i4));
            ys3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((xs3) arrayList.get(i4)).e = i3;
            i3 += ys3Var.getMeasuredHeight();
        }
        ws3Var.n = i3;
    }
}
