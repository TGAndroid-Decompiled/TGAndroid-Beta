package defpackage;

import android.content.Context;
import android.widget.Scroller;
public final class bq8 extends Scroller {
    public final cq8 a;

    public bq8(cq8 cq8Var, Context context) {
        super(context);
        this.a = cq8Var;
    }

    @Override
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        int i6;
        if (this.a.B0) {
            i6 = 3;
        } else {
            i6 = 1;
        }
        super.startScroll(i, i2, i3, i4, i5 * i6);
    }
}
