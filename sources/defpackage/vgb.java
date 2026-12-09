package defpackage;

import android.content.Context;
public final class vgb extends ac6 {
    public final xgb u0;

    public vgb(xgb xgbVar, Context context, float f) {
        super(context, f);
        this.u0 = xgbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
