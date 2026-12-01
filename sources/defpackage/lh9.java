package defpackage;

import android.content.Context;
import android.view.View;
public final class lh9 extends a8 {
    public final int W;
    public long a0;
    public jh9 b0;

    public lh9(int i, vsb vsbVar, Context context) {
        super(0, vsbVar, context, false, false);
        this.W = i;
        setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        c(zsb.E8, zsb.F8);
        setIconColor(-1);
        this.c.setTranslationX(gl.M(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new wc(this, (byte) 15));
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
