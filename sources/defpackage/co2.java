package defpackage;

import android.content.Context;
import android.view.View;
public final class co2 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        do2 do2Var = new do2(context, yxbVar, (byte) 0);
        do2Var.setIsSingleCell(true);
        do2Var.setViewType(35);
        return do2Var;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
