package defpackage;

import android.content.Context;
import android.view.View;
public final class f7a extends rb9 implements z8b {
    public final u7a i3;
    public final u7a j3;

    public f7a(u7a u7aVar, Context context, j63 j63Var) {
        super(context, j63Var);
        this.j3 = u7aVar;
        this.i3 = u7aVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = pm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
