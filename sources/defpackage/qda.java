package defpackage;

import android.content.Context;
import android.view.View;
public final class qda extends View {
    public final byte a;
    public final sda b;

    public qda(sda sdaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sdaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        sda sdaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(sdaVar.d.e), 1073741824));
                return;
            default:
                wda wdaVar = sdaVar.d;
                int i3 = wdaVar.y.J;
                if (i3 >= wdaVar.r.getPaddingTop() && !wdaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
