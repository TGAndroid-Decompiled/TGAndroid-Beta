package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(int i, String str, String str2) {
        yrc M = yrc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((ec) view).a(yrcVar.k, yrcVar.m, yrcVar.n);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ec(z6cVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
