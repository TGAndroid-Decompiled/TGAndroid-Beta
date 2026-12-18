package defpackage;

import android.content.Context;
public final class gqb extends ei6 {
    public final iqb x0;

    public gqb(iqb iqbVar, Context context, float f) {
        super(context, f);
        this.x0 = iqbVar;
    }

    @Override
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
