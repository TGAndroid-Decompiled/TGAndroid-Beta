package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class gt3 extends li0 {
    public lt3 d;

    @Override
    public final of9 a() {
        lt3 lt3Var = new lt3(b6f.w0, this.a);
        this.d = lt3Var;
        lt3Var.r = this;
        return lt3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        lt3 lt3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = lt3Var.f;
        nt3 nt3Var = new nt3(context, lt3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            nt3Var.a((mt3) arrayList.get(i4));
            nt3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((mt3) arrayList.get(i4)).e = i3;
            i3 += nt3Var.getMeasuredHeight();
        }
        lt3Var.n = i3;
    }
}
