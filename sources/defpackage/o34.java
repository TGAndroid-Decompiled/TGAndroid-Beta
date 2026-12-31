package defpackage;

import android.content.Context;
import android.view.View;
public final class o34 extends p5b {
    public final byte S;

    public o34(Context context, boolean z, wue wueVar, byte b) {
        super(wueVar, context, z);
        this.S = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.S) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(82.0f), 1073741824));
                return;
        }
    }
}
