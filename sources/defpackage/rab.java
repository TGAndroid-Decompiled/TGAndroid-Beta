package defpackage;

import android.content.Context;
import android.view.View;
public final class rab extends zef {
    public static final int c = 0;
    public er2 b;

    static {
        zef.h(new zef());
    }

    @Override
    public final void a(rb9 rb9Var, View view, aff affVar) {
        boolean z;
        wla wlaVar = (wla) view;
        if (affVar != null && affVar.h) {
            z = true;
        } else {
            z = false;
        }
        wlaVar.l(z, false);
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        wla wlaVar = (wla) view;
        wlaVar.k(affVar.w, (z77) affVar.H, false);
        wlaVar.j(affVar.e, false);
        wlaVar.l(affVar.h, false);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        if (this.b == null) {
            this.b = new er2(context, wueVar);
        }
        wla wlaVar = new wla(context, this.b, i);
        wlaVar.A0 = true;
        wlaVar.h0 = true;
        return wlaVar;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.r == affVar2.r && affVar.e == affVar2.e && affVar.C == affVar2.C) {
            return true;
        }
        return false;
    }
}
