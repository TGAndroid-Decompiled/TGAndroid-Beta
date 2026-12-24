package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class nu9 extends c8 {
    public final int e0;
    public long f0;
    public lu9 g0;

    public nu9(int i, h8c h8cVar, Context context) {
        super(0, h8cVar, context, false, false);
        this.e0 = i;
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        int i2 = l8c.y8;
        int i3 = l8c.z8;
        c(i2, i3);
        h(l8c.u0(i3, h8cVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(cn.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new ke(this, (byte) 16));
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
