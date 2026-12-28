package defpackage;

import android.content.Context;
public final class b7f extends y5f {
    public final wie f0;
    public vo2 g0;
    public boolean h0;

    public b7f(Context context, wie wieVar) {
        super(6, 0, wieVar, context, false, false);
        this.f0 = wieVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-nm.O(0.33f));
        this.c.setTranslationY(-nm.O(0.67f));
    }

    @Override
    public final void i(int i) {
        vo2 vo2Var;
        super.i(i);
        if (this.h0 && (vo2Var = this.g0) != null) {
            this.a.setImageDrawable(vo2Var);
        }
    }
}
