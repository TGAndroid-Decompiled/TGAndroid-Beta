package defpackage;

import android.content.Context;
import android.widget.Scroller;
public final class r19 extends Scroller {
    public final s19 a;

    public r19(s19 s19Var, Context context) {
        super(context);
        this.a = s19Var;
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
