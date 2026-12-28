package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class bl9 extends a8 {
    public final int e0;
    public long f0;
    public zk9 g0;

    public bl9(int i, wie wieVar, Context context) {
        super(0, wieVar, context, false, false);
        this.e0 = i;
        setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        int i2 = aje.y8;
        int i3 = aje.z8;
        c(i2, i3);
        h(aje.u0(i3, wieVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(nm.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ge(this, (byte) 16));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = nm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
