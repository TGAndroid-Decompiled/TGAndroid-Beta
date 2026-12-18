package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class hv3 extends hi0 {
    public mv3 d;

    @Override
    public final gn9 a() {
        mv3 mv3Var = new mv3(ztc.w0, this.a);
        this.d = mv3Var;
        mv3Var.r = this;
        return mv3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mv3 mv3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = mv3Var.f;
        ov3 ov3Var = new ov3(context, mv3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ov3Var.a((nv3) arrayList.get(i4));
            ov3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((nv3) arrayList.get(i4)).e = i3;
            i3 += ov3Var.getMeasuredHeight();
        }
        mv3Var.n = i3;
    }
}
