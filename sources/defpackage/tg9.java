package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class tg9 extends a8 {
    public final int W;
    public long a0;
    public rg9 b0;

    public tg9(int i, trb trbVar, Context context) {
        super(0, trbVar, context, false, false);
        this.W = i;
        setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        int i2 = xrb.E8;
        int i3 = xrb.F8;
        c(i2, i3);
        g(xrb.v0(i3, trbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(hl.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new xc(this, (byte) 16));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
