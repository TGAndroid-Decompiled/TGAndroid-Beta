package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class tr3 extends kh0 {
    public yr3 d;

    @Override
    public final sc9 a() {
        yr3 yr3Var = new yr3(ygc.t0, this.a);
        this.d = yr3Var;
        yr3Var.r = this;
        return yr3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yr3 yr3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = yr3Var.f;
        as3 as3Var = new as3(context, yr3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            as3Var.a((zr3) arrayList.get(i4));
            as3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((zr3) arrayList.get(i4)).e = i3;
            i3 += as3Var.getMeasuredHeight();
        }
        yr3Var.n = i3;
    }
}
