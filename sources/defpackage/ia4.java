package defpackage;

import android.content.Context;
import android.view.View;
public final class ia4 extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(String str, CharSequence charSequence, int i) {
        kic M = kic.M(ia4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((ja4) view).a(kicVar.A, kicVar.m, kicVar.n);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ja4(0, cybVar, context);
    }
}
