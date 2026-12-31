package defpackage;

import android.widget.ImageView;
public final class cv7 extends rre {
    public ImageView e0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (rf6.a0) {
            M = pm.M(17.0f);
        } else {
            M = i5 - pm.M(41.0f);
        }
        int E = qp8.E(24.0f, i4 - i2, 2);
        this.e0.layout(M, E, pm.M(24.0f) + M, pm.M(24.0f) + E);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e0.measure(i, i2);
    }
}
