package defpackage;

import android.content.Context;
import android.view.View;
public final class p44 extends ebb {
    public final byte P;

    public p44(Context context, boolean z, ewb ewbVar, byte b) {
        super(ewbVar, context, z);
        this.P = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(82.0f), 1073741824));
                return;
        }
    }
}
