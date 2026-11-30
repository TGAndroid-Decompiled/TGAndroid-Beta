package defpackage;

import android.widget.ImageView;
public final class ss7 extends pob {
    public ImageView a0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (xd6.a0) {
            M = hl.M(17.0f);
        } else {
            M = i5 - hl.M(41.0f);
        }
        int D = tn8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, hl.M(24.0f) + M, hl.M(24.0f) + D);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
