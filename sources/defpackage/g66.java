package defpackage;

import android.content.Context;
public final class g66 extends zn8 {
    public final s66 S;

    public g66(s66 s66Var, Context context, trb trbVar) {
        super(trbVar, context, true);
        this.S = s66Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.a2) {
            return;
        }
        super.invalidate();
    }
}
