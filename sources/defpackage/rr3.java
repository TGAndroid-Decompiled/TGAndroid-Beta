package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class rr3 extends fi0 {
    public wr3 d;

    @Override
    public final vb9 a() {
        wr3 wr3Var = new wr3(zhf.w0, this.a);
        this.d = wr3Var;
        wr3Var.r = this;
        return wr3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        wr3 wr3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = wr3Var.f;
        yr3 yr3Var = new yr3(context, wr3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            yr3Var.a((xr3) arrayList.get(i4));
            yr3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((xr3) arrayList.get(i4)).e = i3;
            i3 += yr3Var.getMeasuredHeight();
        }
        wr3Var.n = i3;
    }
}
