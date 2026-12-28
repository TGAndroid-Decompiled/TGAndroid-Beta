package defpackage;

import android.content.Context;
import android.view.View;
public final class k54 extends xab {
    public final byte S;

    public k54(Context context, boolean z, wie wieVar, byte b) {
        super(wieVar, context, z);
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
