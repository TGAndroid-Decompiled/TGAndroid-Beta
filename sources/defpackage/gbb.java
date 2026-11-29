package defpackage;

import android.content.Context;
public final class gbb extends f86 {
    public final ibb u0;

    public gbb(ibb ibbVar, Context context, float f) {
        super(context, f);
        this.u0 = ibbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
