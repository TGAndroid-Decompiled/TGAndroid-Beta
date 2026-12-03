package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class ni9 extends a8 {
    public final int W;
    public long a0;
    public li9 b0;

    public ni9(int i, stb stbVar, Context context) {
        super(0, stbVar, context, false, false);
        this.W = i;
        setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        int i2 = wtb.E8;
        int i3 = wtb.F8;
        c(i2, i3);
        g(wtb.v0(i3, stbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(pl.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new fd(this, (byte) 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
