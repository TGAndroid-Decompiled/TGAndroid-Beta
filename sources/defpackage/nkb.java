package defpackage;

import android.content.Context;
public final class nkb extends md6 {
    public final pkb u0;

    public nkb(pkb pkbVar, Context context, float f) {
        super(context, f);
        this.u0 = pkbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
