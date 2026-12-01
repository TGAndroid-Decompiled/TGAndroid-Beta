package defpackage;

import android.content.Context;
public final class kdb extends l96 {
    public final mdb u0;

    public kdb(mdb mdbVar, Context context, float f) {
        super(context, f);
        this.u0 = mdbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
