package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class un9 extends c8 {
    public final int b0;
    public long c0;
    public sn9 d0;

    public un9(int i, k0c k0cVar, Context context) {
        super(0, k0cVar, context, false, false);
        this.b0 = i;
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        int i2 = p0c.y8;
        int i3 = p0c.z8;
        c(i2, i3);
        h(p0c.u0(i3, k0cVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(bm.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new id(this, (byte) 16));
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
