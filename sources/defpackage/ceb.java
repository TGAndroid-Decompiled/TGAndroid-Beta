package defpackage;

import android.content.Context;
public final class ceb extends ea6 {
    public final eeb u0;

    public ceb(eeb eebVar, Context context, float f) {
        super(context, f);
        this.u0 = eebVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
