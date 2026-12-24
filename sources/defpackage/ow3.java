package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ow3 extends hj0 {
    public tw3 d;

    @Override
    public final zo9 a() {
        tw3 tw3Var = new tw3(hwc.w0, this.a);
        this.d = tw3Var;
        tw3Var.r = this;
        return tw3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        tw3 tw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = tw3Var.f;
        vw3 vw3Var = new vw3(context, tw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vw3Var.a((uw3) arrayList.get(i4));
            vw3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((uw3) arrayList.get(i4)).e = i3;
            i3 += vw3Var.getMeasuredHeight();
        }
        tw3Var.n = i3;
    }
}
