package defpackage;

import android.content.Context;
import android.view.View;
public final class qe4 extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(String str, CharSequence charSequence, int i) {
        yrc M = yrc.M(qe4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((re4) view).a(yrcVar.A, yrcVar.m, yrcVar.n);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new re4(0, z6cVar, context);
    }
}
