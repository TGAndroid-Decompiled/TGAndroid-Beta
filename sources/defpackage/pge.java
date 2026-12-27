package defpackage;

import android.content.Context;
public final class pge extends jfe {
    public final krd f0;
    public kr2 g0;
    public boolean h0;

    public pge(Context context, krd krdVar) {
        super(6, 0, krdVar, context, false, false);
        this.f0 = krdVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-an.O(0.33f));
        this.c.setTranslationY(-an.O(0.67f));
    }

    @Override
    public final void i(int i) {
        kr2 kr2Var;
        super.i(i);
        if (this.h0 && (kr2Var = this.g0) != null) {
            this.a.setImageDrawable(kr2Var);
        }
    }
}
