package defpackage;

import android.content.Context;
import android.view.View;
public final class qea extends View {
    public final byte a;
    public final sea b;

    public qea(sea seaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = seaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        sea seaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(seaVar.d.e), 1073741824));
                return;
            default:
                wea weaVar = seaVar.d;
                int i3 = weaVar.y.J;
                if (i3 >= weaVar.r.getPaddingTop() && !weaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
