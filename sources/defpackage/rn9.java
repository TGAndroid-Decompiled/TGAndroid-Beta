package defpackage;

import android.content.Context;
import android.view.View;
public final class rn9 extends c8 {
    public final int b0;
    public long c0;
    public pn9 d0;

    public rn9(int i, k0c k0cVar, Context context) {
        super(0, k0cVar, context, false, false);
        this.b0 = i;
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c(p0c.y8, p0c.z8);
        setIconColor(-1);
        this.c.setTranslationX(bm.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new id(this, (byte) 15));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = bm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
