package defpackage;

import android.content.Context;
import android.view.View;
public final class laa extends View {
    public final byte a;
    public final naa b;

    public laa(naa naaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = naaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        naa naaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(naaVar.d.e), 1073741824));
                return;
            default:
                raa raaVar = naaVar.d;
                int i3 = raaVar.y.J;
                if (i3 >= raaVar.r.getPaddingTop() && !raaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
