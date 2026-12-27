package defpackage;

import android.content.Context;
import android.view.View;
public final class nla extends oo9 implements tpb {
    public final ema i3;
    public final ema j3;

    public nla(ema emaVar, Context context, ua3 ua3Var) {
        super(context, ua3Var);
        this.j3 = emaVar;
        this.i3 = emaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = an.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
