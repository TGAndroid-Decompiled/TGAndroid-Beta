package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class sl9 extends c8 {
    public final int b0;
    public long c0;
    public ql9 d0;

    public sl9(int i, rxb rxbVar, Context context) {
        super(0, rxbVar, context, false, false);
        this.b0 = i;
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        int i2 = vxb.y8;
        int i3 = vxb.z8;
        c(i2, i3);
        h(vxb.u0(i3, rxbVar), PorterDuff.Mode.SRC_IN);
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
