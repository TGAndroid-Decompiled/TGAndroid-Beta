package defpackage;

import android.content.Context;
public final class p76 extends xp8 {
    public final z76 a0;

    public p76(z76 z76Var, Context context, wue wueVar) {
        super(wueVar, context, true);
        this.a0 = z76Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
