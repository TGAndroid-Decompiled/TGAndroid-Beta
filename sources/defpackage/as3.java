package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class as3 extends vh0 {
    public fs3 d;

    @Override
    public final df9 a() {
        fs3 fs3Var = new fs3(djc.t0, this.a);
        this.d = fs3Var;
        fs3Var.r = this;
        return fs3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        fs3 fs3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = fs3Var.f;
        hs3 hs3Var = new hs3(context, fs3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            hs3Var.a((gs3) arrayList.get(i4));
            hs3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((gs3) arrayList.get(i4)).e = i3;
            i3 += hs3Var.getMeasuredHeight();
        }
        fs3Var.n = i3;
    }
}
