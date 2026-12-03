package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class sr3 extends jh0 {
    public xr3 d;

    @Override
    public final rc9 a() {
        xr3 xr3Var = new xr3(xgc.t0, this.a);
        this.d = xr3Var;
        xr3Var.r = this;
        return xr3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xr3 xr3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = xr3Var.f;
        zr3 zr3Var = new zr3(context, xr3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            zr3Var.a((yr3) arrayList.get(i4));
            zr3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((yr3) arrayList.get(i4)).e = i3;
            i3 += zr3Var.getMeasuredHeight();
        }
        xr3Var.n = i3;
    }
}
