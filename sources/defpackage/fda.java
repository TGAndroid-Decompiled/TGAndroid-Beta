package defpackage;

import android.content.Context;
import android.view.View;
public final class fda extends ch9 implements dgb {
    public final wda i3;
    public final wda j3;

    public fda(wda wdaVar, Context context, y73 y73Var) {
        super(context, y73Var);
        this.j3 = wdaVar;
        this.i3 = wdaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = nm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
