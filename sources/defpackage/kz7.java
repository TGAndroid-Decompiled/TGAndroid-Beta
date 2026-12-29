package defpackage;

import android.widget.ImageView;
public final class kz7 extends pie {
    public ImageView e0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (fj6.a0) {
            M = nm.M(17.0f);
        } else {
            M = i5 - nm.M(41.0f);
        }
        int E = nu8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, nm.M(24.0f) + M, nm.M(24.0f) + E);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
