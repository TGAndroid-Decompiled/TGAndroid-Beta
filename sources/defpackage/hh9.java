package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class hh9 extends c8 {
    public final int e0;
    public long f0;
    public fh9 g0;

    public hh9(int i, wue wueVar, Context context) {
        super(0, wueVar, context, false, false);
        this.e0 = i;
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        int i2 = ave.y8;
        int i3 = ave.z8;
        c(i2, i3);
        h(ave.u0(i3, wueVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(pm.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ie(this, (byte) 16));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
