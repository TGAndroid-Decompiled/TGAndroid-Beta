package defpackage;

import android.content.Context;
import android.view.View;
public final class sc6 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((tc6) view).set((yc6) affVar.H);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        tc6 tc6Var = new tc6(i, context, false);
        tc6Var.setLayoutParams(new dc9(-2, -2));
        return tc6Var;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.H == affVar2.H) {
            return true;
        }
        return false;
    }
}
