package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class bq3 extends lg0 {
    public gq3 d;

    @Override
    public final r99 a() {
        gq3 gq3Var = new gq3(pdc.t0, this.a);
        this.d = gq3Var;
        gq3Var.r = this;
        return gq3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gq3 gq3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = gq3Var.f;
        iq3 iq3Var = new iq3(context, gq3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iq3Var.a((hq3) arrayList.get(i4));
            iq3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((hq3) arrayList.get(i4)).e = i3;
            i3 += iq3Var.getMeasuredHeight();
        }
        gq3Var.n = i3;
    }
}
