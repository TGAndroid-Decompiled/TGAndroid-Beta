package defpackage;

import android.content.Context;
import android.view.View;
public final class jt9 extends c8 {
    public final int e0;
    public long f0;
    public ht9 g0;

    public jt9(int i, z6c z6cVar, Context context) {
        super(0, z6cVar, context, false, false);
        this.e0 = i;
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c(d7c.y8, d7c.z8);
        setIconColor(-1);
        this.c.setTranslationX(cn.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ke(this, (byte) 15));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cn.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
