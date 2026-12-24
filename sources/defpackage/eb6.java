package defpackage;

import android.content.Context;
public final class eb6 extends cv8 {
    public final qb6 U;

    public eb6(qb6 qb6Var, Context context, k0c k0cVar) {
        super(k0cVar, context, true);
        this.U = qb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.U.W1) {
            return;
        }
        super.invalidate();
    }
}
