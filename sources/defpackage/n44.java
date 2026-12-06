package defpackage;

import android.content.Context;
import android.view.View;
public final class n44 extends nab {
    public final byte P;

    public n44(Context context, boolean z, nvb nvbVar, byte b) {
        super(nvbVar, context, z);
        this.P = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(82.0f), 1073741824));
                return;
        }
    }
}
