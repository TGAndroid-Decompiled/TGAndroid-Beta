package defpackage;

import android.content.Context;
import android.view.View;
public final class qm9 extends a8 {
    public final int e0;
    public long f0;
    public om9 g0;

    public qm9(int i, ule uleVar, Context context) {
        super(0, uleVar, context, false, false);
        this.e0 = i;
        setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        c(yle.y8, yle.z8);
        setIconColor(-1);
        this.c.setTranslationX(nm.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ge(this, (byte) 15));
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
