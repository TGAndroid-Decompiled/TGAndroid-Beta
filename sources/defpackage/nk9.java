package defpackage;

import android.content.Context;
import android.view.View;
public final class nk9 extends c8 {
    public final int b0;
    public long c0;
    public lk9 d0;

    public nk9(int i, ewb ewbVar, Context context) {
        super(0, ewbVar, context, false, false);
        this.b0 = i;
        setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        c(jwb.E8, jwb.F8);
        setIconColor(-1);
        this.c.setTranslationX(am.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new hd(this, (byte) 15));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = am.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
