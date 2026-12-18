package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, int i2, CharSequence charSequence, String str) {
        zqc M = zqc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231110;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((cc) view).a(zqcVar.A, zqcVar.k, zqcVar.m, zqcVar.n);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new cc(context, f6cVar);
    }
}
