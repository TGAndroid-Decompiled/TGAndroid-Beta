package defpackage;

import android.content.Context;
import android.view.View;
public final class dg6 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((eg6) view).set((gg6) gicVar.H);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new eg6(context);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.H == gicVar2.H) {
            return true;
        }
        return false;
    }
}
