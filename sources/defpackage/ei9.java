package defpackage;

import android.content.Context;
import android.view.View;
public final class ei9 extends a8 {
    public final int W;
    public long a0;
    public ci9 b0;

    public ei9(int i, stb stbVar, Context context) {
        super(0, stbVar, context, false, false);
        this.W = i;
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        c(xtb.E8, xtb.F8);
        setIconColor(-1);
        this.c.setTranslationX(ol.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ed(this, (byte) 15));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ol.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
