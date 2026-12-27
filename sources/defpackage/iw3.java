package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class iw3 extends ej0 {
    public nw3 d;

    @Override
    public final to9 a() {
        nw3 nw3Var = new nw3(mfe.w0, this.a);
        this.d = nw3Var;
        nw3Var.r = this;
        return nw3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nw3 nw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = nw3Var.f;
        pw3 pw3Var = new pw3(context, nw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            pw3Var.a((ow3) arrayList.get(i4));
            pw3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((ow3) arrayList.get(i4)).e = i3;
            i3 += pw3Var.getMeasuredHeight();
        }
        nw3Var.n = i3;
    }
}
