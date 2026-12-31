package defpackage;

import android.content.Context;
import android.view.View;
public final class eh9 extends c8 {
    public final int e0;
    public long f0;
    public ch9 g0;

    public eh9(int i, wue wueVar, Context context) {
        super(0, wueVar, context, false, false);
        this.e0 = i;
        setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c(ave.y8, ave.z8);
        setIconColor(-1);
        this.c.setTranslationX(pm.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ie(this, (byte) 15));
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
