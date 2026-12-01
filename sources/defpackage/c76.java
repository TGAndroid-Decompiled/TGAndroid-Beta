package defpackage;

import android.content.Context;
public final class c76 extends fp8 {
    public final o76 S;

    public c76(o76 o76Var, Context context, atb atbVar) {
        super(atbVar, context, true);
        this.S = o76Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
