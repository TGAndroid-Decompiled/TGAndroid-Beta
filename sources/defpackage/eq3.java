package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class eq3 extends lg0 {
    public jq3 d;

    @Override
    public final xa9 a() {
        jq3 jq3Var = new jq3(wec.t0, this.a);
        this.d = jq3Var;
        jq3Var.r = this;
        return jq3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jq3 jq3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = jq3Var.f;
        lq3 lq3Var = new lq3(context, jq3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            lq3Var.a((kq3) arrayList.get(i4));
            lq3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((kq3) arrayList.get(i4)).e = i3;
            i3 += lq3Var.getMeasuredHeight();
        }
        jq3Var.n = i3;
    }
}
