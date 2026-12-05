package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class tj9 extends b8 {
    public final int W;
    public long a0;
    public rj9 b0;

    public tj9(int i, hvb hvbVar, Context context) {
        super(0, hvbVar, context, false, false);
        this.W = i;
        setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        int i2 = lvb.E8;
        int i3 = lvb.F8;
        c(i2, i3);
        g(lvb.v0(i3, hvbVar), PorterDuff.Mode.SRC_IN);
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
