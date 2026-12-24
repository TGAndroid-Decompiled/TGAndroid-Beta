package defpackage;

import android.content.Context;
import android.view.View;
public final class i52 extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(CharSequence charSequence, String str) {
        htc M = htc.M(i52.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        j52 j52Var = (j52) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        j52Var.b.setText(charSequence);
        j52Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new j52(context, h8cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
