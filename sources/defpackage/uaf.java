package defpackage;

import android.content.Context;
public final class uaf extends q9f {
    public final ule f0;
    public wo2 g0;
    public boolean h0;

    public uaf(Context context, ule uleVar) {
        super(6, 0, uleVar, context, false, false);
        this.f0 = uleVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-nm.O(0.33f));
        this.c.setTranslationY(-nm.O(0.67f));
    }

    @Override
    public final void i(int i) {
        wo2 wo2Var;
        super.i(i);
        if (this.h0 && (wo2Var = this.g0) != null) {
            this.a.setImageDrawable(wo2Var);
        }
    }
}
