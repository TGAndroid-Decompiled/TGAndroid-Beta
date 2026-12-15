package defpackage;

import android.content.Context;
public final class kib extends xc6 {
    public final mib u0;

    public kib(mib mibVar, Context context, float f) {
        super(context, f);
        this.u0 = mibVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
