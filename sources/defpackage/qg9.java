package defpackage;

import android.content.Context;
import android.view.View;
public final class qg9 extends a8 {
    public final int W;
    public long a0;
    public og9 b0;

    public qg9(int i, trb trbVar, Context context) {
        super(0, trbVar, context, false, false);
        this.W = i;
        setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        c(xrb.E8, xrb.F8);
        setIconColor(-1);
        this.c.setTranslationX(hl.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new xc(this, (byte) 15));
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
