package defpackage;

import android.content.Context;
public final class bgb extends va6 {
    public final dgb u0;

    public bgb(dgb dgbVar, Context context, float f) {
        super(context, f);
        this.u0 = dgbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
