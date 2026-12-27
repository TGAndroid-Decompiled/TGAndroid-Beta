package defpackage;

import android.widget.ImageView;
public final class k58 extends hod {
    public ImageView e0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (qo6.a0) {
            M = an.M(17.0f);
        } else {
            M = i5 - an.M(41.0f);
        }
        int E = g19.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, an.M(24.0f) + M, an.M(24.0f) + E);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
