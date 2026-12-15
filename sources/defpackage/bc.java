package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(int i, int i2, CharSequence charSequence, String str) {
        kic M = kic.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231110;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((cc) view).a(kicVar.A, kicVar.k, kicVar.m, kicVar.n);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new cc(context, cybVar);
    }
}
