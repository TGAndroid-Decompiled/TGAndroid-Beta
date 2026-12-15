package defpackage;

import android.content.Context;
import android.view.View;
public final class dc extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(int i, String str, String str2) {
        iic M = iic.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ((ec) view).a(iicVar.k, iicVar.m, iicVar.n);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new ec(aybVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
