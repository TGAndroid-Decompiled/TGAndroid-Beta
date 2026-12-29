package defpackage;

import android.content.Context;
public final class mib extends gd6 {
    public final oib x0;

    public mib(oib oibVar, Context context, float f) {
        super(context, f);
        this.x0 = oibVar;
    }

    @Override
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
