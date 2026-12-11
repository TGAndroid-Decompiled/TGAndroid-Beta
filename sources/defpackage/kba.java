package defpackage;

import android.content.Context;
import android.view.View;
public final class kba extends View {
    public final byte a;
    public final mba b;

    public kba(mba mbaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mbaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        mba mbaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(mbaVar.d.e), 1073741824));
                return;
            default:
                qba qbaVar = mbaVar.d;
                int i3 = qbaVar.y.J;
                if (i3 >= qbaVar.r.getPaddingTop() && !qbaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
