package defpackage;

import android.content.Context;
import android.view.View;
public final class fea extends bi9 implements eib {
    public final wea f3;
    public final wea g3;

    public fea(wea weaVar, Context context, n83 n83Var) {
        super(context, n83Var);
        this.g3 = weaVar;
        this.f3 = weaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = bm.M(this.f3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.g3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
