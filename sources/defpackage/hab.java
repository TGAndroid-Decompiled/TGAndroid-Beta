package defpackage;

import android.content.Context;
import android.view.View;
public final class hab extends sac {
    public static final int c = 0;
    public ce4 b;

    static {
        sac.h(new sac());
    }

    @Override
    public final void a(l99 l99Var, View view, tac tacVar) {
        boolean z;
        vla vlaVar = (vla) view;
        if (tacVar != null && tacVar.h) {
            z = true;
        } else {
            z = false;
        }
        vlaVar.l(z, false);
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        vla vlaVar = (vla) view;
        vlaVar.k(tacVar.w, (y57) tacVar.H, false);
        vlaVar.i(tacVar.e, false);
        vlaVar.l(tacVar.h, false);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        if (this.b == null) {
            this.b = new ce4(context, kqbVar);
        }
        vla vlaVar = new vla(context, this.b, i);
        vlaVar.x0 = true;
        vlaVar.e0 = true;
        return vlaVar;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.r == tacVar2.r && tacVar.e == tacVar2.e && tacVar.C == tacVar2.C) {
            return true;
        }
        return false;
    }
}
