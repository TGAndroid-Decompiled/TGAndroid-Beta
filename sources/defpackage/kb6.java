package defpackage;

import android.content.Context;
import android.view.View;
public final class kb6 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((lb6) view).set((nb6) ebcVar.H);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new lb6(context);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.H == ebcVar2.H) {
            return true;
        }
        return false;
    }
}
