package defpackage;

import android.content.Context;
public final class rgb extends zb6 {
    public final tgb u0;

    public rgb(tgb tgbVar, Context context, float f) {
        super(context, f);
        this.u0 = tgbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
