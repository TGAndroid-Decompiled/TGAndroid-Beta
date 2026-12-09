package defpackage;

import android.content.Context;
import android.view.View;
public final class rba extends View {
    public final byte a;
    public final tba b;

    public rba(tba tbaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tbaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        tba tbaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(tbaVar.d.e), 1073741824));
                return;
            default:
                xba xbaVar = tbaVar.d;
                int i3 = xbaVar.y.J;
                if (i3 >= xbaVar.r.getPaddingTop() && !xbaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
