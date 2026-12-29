package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, String str, String str2) {
        v6f M = v6f.M(bc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((cc) view).a(v6fVar.k, v6fVar.m, v6fVar.n);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new cc(uleVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
