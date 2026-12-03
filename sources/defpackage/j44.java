package defpackage;

import android.content.Context;
import android.view.View;
public final class j44 extends r8b {
    public final byte P;

    public j44(Context context, boolean z, stb stbVar, byte b) {
        super(stbVar, context, z);
        this.P = b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.P) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(82.0f), 1073741824));
                return;
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(82.0f), 1073741824));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(82.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(82.0f), 1073741824));
                return;
        }
    }
}
