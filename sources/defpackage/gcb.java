package defpackage;

import android.content.Context;
public final class gcb extends n86 {
    public final icb u0;

    public gcb(icb icbVar, Context context, float f) {
        super(context, f);
        this.u0 = icbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
