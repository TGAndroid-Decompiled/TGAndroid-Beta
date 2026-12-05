package defpackage;

import android.content.Context;
public final class sfb extends qa6 {
    public final ufb u0;

    public sfb(ufb ufbVar, Context context, float f) {
        super(context, f);
        this.u0 = ufbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
