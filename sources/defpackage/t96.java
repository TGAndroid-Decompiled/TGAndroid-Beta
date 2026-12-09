package defpackage;

import android.content.Context;
public final class t96 extends ps8 {
    public final fa6 S;

    public t96(fa6 fa6Var, Context context, iwb iwbVar) {
        super(iwbVar, context, true);
        this.S = fa6Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
