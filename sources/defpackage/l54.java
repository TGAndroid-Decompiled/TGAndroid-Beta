package defpackage;

import android.content.Context;
import android.view.View;
public final class l54 extends qcb {
    public final byte S;

    public l54(Context context, boolean z, ule uleVar, byte b) {
        super(uleVar, context, z);
        this.S = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.S) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(82.0f), 1073741824));
                return;
        }
    }
}
