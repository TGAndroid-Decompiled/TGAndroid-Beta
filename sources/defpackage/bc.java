package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(int i, String str, String str2) {
        d3f M = d3f.M(bc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((cc) view).a(d3fVar.k, d3fVar.m, d3fVar.n);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new cc(wieVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
