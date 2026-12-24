package defpackage;

import android.content.Context;
import android.view.View;
public final class g94 extends mmb {
    public final byte S;

    public g94(Context context, boolean z, h8c h8cVar, byte b) {
        super(h8cVar, context, z);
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
