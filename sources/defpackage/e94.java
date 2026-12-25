package defpackage;

import android.content.Context;
import android.view.View;
public final class e94 extends nlb {
    public final byte S;

    public e94(Context context, boolean z, z6c z6cVar, byte b) {
        super(z6cVar, context, z);
        this.S = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.S) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(82.0f), 1073741824));
                return;
        }
    }
}
