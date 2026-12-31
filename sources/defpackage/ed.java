package defpackage;

import android.content.Context;
import android.view.View;
public final class ed extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        fd fdVar = (fd) view;
        vfd vfdVar = (vfd) affVar.H;
        boolean z2 = affVar.e;
        boolean z3 = true;
        if (affVar.A != 1) {
            z3 = false;
        }
        fdVar.a(vfdVar, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new fd(i, wueVar, context);
    }
}
