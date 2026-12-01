package defpackage;

import android.content.Context;
import android.view.View;
public final class n34 extends u7b {
    public final byte P;

    public n34(Context context, boolean z, vsb vsbVar, byte b) {
        super(vsbVar, context, z);
        this.P = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(82.0f), 1073741824));
                return;
        }
    }
}
