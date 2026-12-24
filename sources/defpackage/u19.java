package defpackage;

import android.content.Context;
import android.widget.Scroller;
public final class u19 extends Scroller {
    public final v19 a;

    public u19(v19 v19Var, Context context) {
        super(context);
        this.a = v19Var;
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
