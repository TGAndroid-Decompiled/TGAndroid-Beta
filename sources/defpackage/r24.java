package defpackage;

import android.content.Context;
import android.view.View;
public final class r24 extends s6b {
    public final byte P;

    public r24(Context context, boolean z, trb trbVar, byte b) {
        super(trbVar, context, z);
        this.P = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(82.0f), 1073741824));
                return;
        }
    }
}
