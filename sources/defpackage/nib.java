package defpackage;

import android.content.Context;
public final class nib extends yc6 {
    public final pib u0;

    public nib(pib pibVar, Context context, float f) {
        super(context, f);
        this.u0 = pibVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
