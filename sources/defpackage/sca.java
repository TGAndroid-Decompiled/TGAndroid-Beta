package defpackage;

import android.content.Context;
import android.view.View;
public final class sca extends View {
    public final byte a;
    public final uca b;

    public sca(uca ucaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ucaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        uca ucaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(ucaVar.d.e), 1073741824));
                return;
            default:
                yca ycaVar = ucaVar.d;
                int i3 = ycaVar.y.J;
                if (i3 >= ycaVar.r.getPaddingTop() && !ycaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
