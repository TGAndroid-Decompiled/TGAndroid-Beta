package defpackage;

import android.content.Context;
import android.view.View;
public final class d32 extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(CharSequence charSequence, String str) {
        d3f M = d3f.M(d32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        e32 e32Var = (e32) view;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        e32Var.b.setText(charSequence);
        e32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new e32(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
