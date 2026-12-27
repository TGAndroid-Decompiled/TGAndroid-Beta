package defpackage;

import android.content.Context;
import android.view.View;
public final class a94 extends fmb {
    public final byte S;

    public a94(Context context, boolean z, krd krdVar, byte b) {
        super(krdVar, context, z);
        this.S = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.S) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(82.0f), 1073741824));
                return;
        }
    }
}
