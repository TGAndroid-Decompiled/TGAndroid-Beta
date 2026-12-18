package defpackage;

import android.content.Context;
import android.view.View;
public final class cka extends bn9 implements bob {
    public final uka j3;
    public final uka k3;

    public cka(uka ukaVar, Context context, y93 y93Var) {
        super(context, y93Var);
        this.k3 = ukaVar;
        this.j3 = ukaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = cm.M(this.j3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.k3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
