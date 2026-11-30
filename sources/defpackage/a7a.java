package defpackage;

import android.content.Context;
import android.view.View;
public final class a7a extends ra9 implements fab {
    public final r7a f3;
    public final r7a g3;

    public a7a(r7a r7aVar, Context context, j63 j63Var) {
        super(context, j63Var);
        this.g3 = r7aVar;
        this.f3 = r7aVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = hl.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
