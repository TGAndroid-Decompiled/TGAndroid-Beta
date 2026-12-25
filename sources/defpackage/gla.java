package defpackage;

import android.content.Context;
import android.view.View;
public final class gla extends View {
    public final byte a;
    public final ila b;

    public gla(ila ilaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ilaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ila ilaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(ilaVar.d.e), 1073741824));
                return;
            default:
                mla mlaVar = ilaVar.d;
                int i3 = mlaVar.y.J;
                if (i3 >= mlaVar.r.getPaddingTop() && !mlaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
