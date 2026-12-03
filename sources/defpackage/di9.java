package defpackage;

import android.content.Context;
import android.view.View;
public final class di9 extends a8 {
    public final int W;
    public long a0;
    public bi9 b0;

    public di9(int i, rtb rtbVar, Context context) {
        super(0, rtbVar, context, false, false);
        this.W = i;
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        c(wtb.E8, wtb.F8);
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
