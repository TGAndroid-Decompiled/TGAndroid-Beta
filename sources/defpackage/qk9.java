package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class qk9 extends c8 {
    public final int b0;
    public long c0;
    public ok9 d0;

    public qk9(int i, ewb ewbVar, Context context) {
        super(0, ewbVar, context, false, false);
        this.b0 = i;
        setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        int i2 = jwb.E8;
        int i3 = jwb.F8;
        c(i2, i3);
        h(jwb.w0(i3, ewbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(am.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new hd(this, (byte) 16));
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
