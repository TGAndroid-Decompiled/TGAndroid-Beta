package defpackage;

import android.content.Context;
import android.view.View;
public final class bc extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(int i, int i2, CharSequence charSequence, String str) {
        yrc M = yrc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231111;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((cc) view).a(yrcVar.A, yrcVar.k, yrcVar.m, yrcVar.n);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new cc(context, z6cVar);
    }
}
