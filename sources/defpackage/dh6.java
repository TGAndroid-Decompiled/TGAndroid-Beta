package defpackage;

import android.content.Context;
public final class dh6 extends r09 {
    public final ph6 a0;

    public dh6(ph6 ph6Var, Context context, z6c z6cVar) {
        super(z6cVar, context, true);
        this.a0 = ph6Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
