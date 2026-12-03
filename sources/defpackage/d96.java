package defpackage;

import android.content.Context;
import android.view.View;
public final class d96 extends gd0 {
    public final a91 e;

    public d96(a91 a91Var, Context context) {
        super(context, false);
        this.e = a91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int h;
        int min = Math.min(3, ((f96) this.e.d).x);
        if (min == 0) {
            h = 0;
        } else {
            h = cq1.h(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(h), 1073741824), i2);
    }
}
