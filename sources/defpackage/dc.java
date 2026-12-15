package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(int i, String str, String str2) {
        gic M = gic.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((ec) view).a(gicVar.k, gicVar.m, gicVar.n);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ec(yxbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
