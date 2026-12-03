package defpackage;

import android.content.Context;
import android.view.View;
public final class s8a extends lc9 implements ccb {
    public final j9a f3;
    public final j9a g3;

    public s8a(j9a j9aVar, Context context, w73 w73Var) {
        super(context, w73Var);
        this.g3 = j9aVar;
        this.f3 = j9aVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = ol.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
