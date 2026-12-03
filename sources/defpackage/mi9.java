package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class mi9 extends a8 {
    public final int W;
    public long a0;
    public ki9 b0;

    public mi9(int i, rtb rtbVar, Context context) {
        super(0, rtbVar, context, false, false);
        this.W = i;
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        int i2 = wtb.E8;
        int i3 = wtb.F8;
        c(i2, i3);
        g(wtb.v0(i3, rtbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(ol.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ed(this, (byte) 17));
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
