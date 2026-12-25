package defpackage;

import android.content.Context;
import android.view.View;
public final class uka extends un9 implements apb {
    public final mla i3;
    public final mla j3;

    public uka(mla mlaVar, Context context, ab3 ab3Var) {
        super(context, ab3Var);
        this.j3 = mlaVar;
        this.i3 = mlaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = cn.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
