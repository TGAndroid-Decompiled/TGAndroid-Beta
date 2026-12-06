package defpackage;

import android.content.Context;
public final class n86 extends kr8 {
    public final z86 S;

    public n86(z86 z86Var, Context context, nvb nvbVar) {
        super(nvbVar, context, true);
        this.S = z86Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
