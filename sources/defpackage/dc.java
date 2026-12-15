package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(int i, String str, String str2) {
        kic M = kic.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((ec) view).a(kicVar.k, kicVar.m, kicVar.n);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ec(cybVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
