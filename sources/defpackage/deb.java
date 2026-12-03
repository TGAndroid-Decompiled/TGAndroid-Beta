package defpackage;

import android.content.Context;
public final class deb extends ga6 {
    public final feb u0;

    public deb(feb febVar, Context context, float f) {
        super(context, f);
        this.u0 = febVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
