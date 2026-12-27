package defpackage;

import android.content.Context;
import android.view.View;
public final class du9 extends c8 {
    public final int e0;
    public long f0;
    public bu9 g0;

    public du9(int i, krd krdVar, Context context) {
        super(0, krdVar, context, false, false);
        this.e0 = i;
        setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c(ord.y8, ord.z8);
        setIconColor(-1);
        this.c.setTranslationX(an.M(2.0f));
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
            size = an.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
