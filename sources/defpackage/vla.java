package defpackage;

import android.content.Context;
import android.view.View;
public final class vla extends uo9 implements aqb {
    public final mma i3;
    public final mma j3;

    public vla(mma mmaVar, Context context, cb3 cb3Var) {
        super(context, cb3Var);
        this.j3 = mmaVar;
        this.i3 = mmaVar;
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
