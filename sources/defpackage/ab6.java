package defpackage;

import android.content.Context;
public final class ab6 extends uu8 {
    public final kb6 a0;

    public ab6(kb6 kb6Var, Context context, ule uleVar) {
        super(uleVar, context, true);
        this.a0 = kb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
