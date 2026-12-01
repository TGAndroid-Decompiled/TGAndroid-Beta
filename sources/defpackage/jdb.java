package defpackage;

import android.content.Context;
public final class jdb extends l96 {
    public final ldb u0;

    public jdb(ldb ldbVar, Context context, float f) {
        super(context, f);
        this.u0 = ldbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
