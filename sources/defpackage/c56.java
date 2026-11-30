package defpackage;

import android.content.Context;
public final class c56 extends rm8 {
    public final o56 S;

    public c56(o56 o56Var, Context context, kqb kqbVar) {
        super(kqbVar, context, true);
        this.S = o56Var;
    }

    @Override
    public final void invalidate() {
        if (this.S.a2) {
            return;
        }
        super.invalidate();
    }
}
