package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, String str, String str2) {
        zqc M = zqc.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((ec) view).a(zqcVar.k, zqcVar.m, zqcVar.n);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ec(f6cVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
