package defpackage;

import android.content.Context;
public final class sa6 extends lt8 {
    public final eb6 S;

    public sa6(eb6 eb6Var, Context context, cyb cybVar) {
        super(cybVar, context, true);
        this.S = eb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
