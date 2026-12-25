package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class mw3 extends hj0 {
    public rw3 d;

    @Override
    public final zn9 a() {
        rw3 rw3Var = new rw3(yuc.w0, this.a);
        this.d = rw3Var;
        rw3Var.r = this;
        return rw3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        rw3 rw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = rw3Var.f;
        tw3 tw3Var = new tw3(context, rw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            tw3Var.a((sw3) arrayList.get(i4));
            tw3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((sw3) arrayList.get(i4)).e = i3;
            i3 += tw3Var.getMeasuredHeight();
        }
        rw3Var.n = i3;
    }
}
