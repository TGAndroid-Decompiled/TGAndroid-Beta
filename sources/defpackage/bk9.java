package defpackage;

import android.content.Context;
import android.view.View;
public final class bk9 extends c8 {
    public final int b0;
    public long c0;
    public zj9 d0;

    public bk9(int i, nvb nvbVar, Context context) {
        super(0, nvbVar, context, false, false);
        this.b0 = i;
        setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        c(svb.E8, svb.F8);
        setIconColor(-1);
        this.c.setTranslationX(ul.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new jd(this, (byte) 16));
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
