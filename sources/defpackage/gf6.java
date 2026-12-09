package defpackage;

import android.content.Context;
import android.view.View;
public final class gf6 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((hf6) view).set((jf6) sgcVar.H);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new hf6(context);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.H == sgcVar2.H) {
            return true;
        }
        return false;
    }
}
