package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
public final class uh9 extends a8 {
    public final int W;
    public long a0;
    public sh9 b0;

    public uh9(int i, vsb vsbVar, Context context) {
        super(0, vsbVar, context, false, false);
        this.W = i;
        setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        int i2 = zsb.E8;
        int i3 = zsb.F8;
        c(i2, i3);
        g(zsb.v0(i3, vsbVar), PorterDuff.Mode.SRC_IN);
        this.c.setTranslationX(gl.M(2.0f));
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new wc(this, (byte) 17));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = gl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
