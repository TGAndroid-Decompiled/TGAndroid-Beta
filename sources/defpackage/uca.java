package defpackage;

import android.content.Context;
import android.view.View;
public final class uca extends View {
    public final byte a;
    public final wca b;

    public uca(wca wcaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wcaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wca wcaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(wcaVar.d.e), 1073741824));
                return;
            default:
                ada adaVar = wcaVar.d;
                int i3 = adaVar.y.J;
                if (i3 >= adaVar.r.getPaddingTop() && !adaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
