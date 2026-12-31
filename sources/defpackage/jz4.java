package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class jz4 extends View {
    public final nz4 a;

    public jz4(nz4 nz4Var, Context context) {
        super(context);
        this.a = nz4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = nz4.U1;
        nz4 nz4Var = this.a;
        ArrayList arrayList = nz4Var.m1;
        pv pvVar = nz4Var.q1;
        int measuredHeight = pvVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = pm.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + nz4Var.C1) - pvVar.getPaddingTop()) - M) - pvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
