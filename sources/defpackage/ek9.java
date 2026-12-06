package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class ek9 extends c8 {
    public final int b0;
    public long c0;
    public ck9 d0;

    public ek9(int i, nvb nvbVar, Context context) {
        super(0, nvbVar, context, false, false);
        this.b0 = i;
        setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        int i2 = svb.E8;
        int i3 = svb.F8;
        c(i2, i3);
        h(svb.w0(i3, nvbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(ul.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new jd(this, (byte) 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ul.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
