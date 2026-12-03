package defpackage;

import android.widget.ImageView;
public final class nu7 extends qqb {
    public ImageView a0;

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (qf6.a0) {
            M = pl.M(17.0f);
        } else {
            M = i5 - pl.M(41.0f);
        }
        int D = op8.D(24.0f, i4 - i2, 2);
        this.a0.layout(M, D, pl.M(24.0f) + M, pl.M(24.0f) + D);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a0.measure(i, i2);
    }
}
