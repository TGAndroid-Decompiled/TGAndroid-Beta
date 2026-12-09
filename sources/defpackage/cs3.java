package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class cs3 extends uh0 {
    public hs3 d;

    @Override
    public final mf9 a() {
        hs3 hs3Var = new hs3(njc.t0, this.a);
        this.d = hs3Var;
        hs3Var.r = this;
        return hs3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hs3 hs3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = hs3Var.f;
        js3 js3Var = new js3(context, hs3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            js3Var.a((is3) arrayList.get(i4));
            js3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((is3) arrayList.get(i4)).e = i3;
            i3 += js3Var.getMeasuredHeight();
        }
        hs3Var.n = i3;
    }
}
