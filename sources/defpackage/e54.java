package defpackage;

import android.content.Context;
import android.view.View;
public final class e54 extends reb {
    public final byte P;

    public e54(Context context, boolean z, k0c k0cVar, byte b) {
        super(k0cVar, context, z);
        this.P = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(82.0f), 1073741824));
                return;
        }
    }
}
