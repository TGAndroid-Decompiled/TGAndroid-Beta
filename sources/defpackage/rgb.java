package defpackage;

import android.content.Context;
public final class rgb extends cd6 {
    public final tgb x0;

    public rgb(tgb tgbVar, Context context, float f) {
        super(context, f);
        this.x0 = tgbVar;
    }

    @Override
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
