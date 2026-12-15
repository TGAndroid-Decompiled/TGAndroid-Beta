package defpackage;

import android.content.Context;
import android.view.View;
public final class rca extends View {
    public final byte a;
    public final tca b;

    public rca(tca tcaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tcaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        tca tcaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(tcaVar.d.e), 1073741824));
                return;
            default:
                xca xcaVar = tcaVar.d;
                int i3 = xcaVar.y.J;
                if (i3 >= xcaVar.r.getPaddingTop() && !xcaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
