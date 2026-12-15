package defpackage;

import android.content.Context;
import android.view.View;
public final class tka extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((uka) view).set(gicVar.A);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.A == gicVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new uka(context, yxbVar);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }
}
