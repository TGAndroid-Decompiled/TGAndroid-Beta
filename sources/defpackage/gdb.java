package defpackage;

import android.content.Context;
public final class gdb extends l96 {
    public final idb u0;

    public gdb(idb idbVar, Context context, float f) {
        super(context, f);
        this.u0 = idbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
