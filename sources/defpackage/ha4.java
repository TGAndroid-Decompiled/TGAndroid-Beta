package defpackage;

import android.content.Context;
import android.view.View;
public final class ha4 extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(String str, CharSequence charSequence, int i) {
        gic M = gic.M(ha4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((ia4) view).a(gicVar.A, gicVar.m, gicVar.n);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ia4(0, yxbVar, context);
    }
}
