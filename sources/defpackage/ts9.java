package defpackage;

import android.content.Context;
import android.view.View;
public final class ts9 extends c8 {
    public final int e0;
    public long f0;
    public rs9 g0;

    public ts9(int i, f6c f6cVar, Context context) {
        super(0, f6cVar, context, false, false);
        this.e0 = i;
        setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        c(j6c.y8, j6c.z8);
        setIconColor(-1);
        this.c.setTranslationX(cm.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new jd(this, (byte) 15));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
