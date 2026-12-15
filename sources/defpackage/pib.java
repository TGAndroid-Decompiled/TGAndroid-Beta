package defpackage;

import android.content.Context;
public final class pib extends ad6 {
    public final rib u0;

    public pib(rib ribVar, Context context, float f) {
        super(context, f);
        this.u0 = ribVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
