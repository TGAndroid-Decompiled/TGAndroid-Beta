package defpackage;

import android.content.Context;
import android.view.View;
public final class g52 extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(CharSequence charSequence, String str) {
        yrc M = yrc.M(g52.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        h52 h52Var = (h52) view;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        h52Var.b.setText(charSequence);
        h52Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new h52(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
