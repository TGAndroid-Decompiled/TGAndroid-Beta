package defpackage;

import android.content.Context;
import android.view.View;
public final class tf9 extends a8 {
    public final int W;
    public long a0;
    public rf9 b0;

    public tf9(int i, wqb wqbVar, Context context) {
        super(0, wqbVar, context, false, false);
        this.W = i;
        setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        c(brb.E8, brb.F8);
        setIconColor(-1);
        this.c.setTranslationX(hm.L(2.0f));
        this.c.setScaleX(1.2f);
        this.c.setScaleY(1.2f);
        a(2);
        setBackground(null);
        this.c.addOnAttachStateChangeListener(new xd(this, (byte) 15));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hm.L(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }
}
